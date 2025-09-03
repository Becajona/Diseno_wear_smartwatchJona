package com.example.diseowear_2.presentation


import android.content.Context
import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.TimeText
import kotlinx.coroutines.delay
import com.example.diseowear_2.R

// ---- Modelo de Canción ----
data class Song(
    val title: String,
    val artist: String,
    val albumImage: Int,
    val audioResId: Int
)

private val songList = listOf(
    Song("Hey Jude", "The Beatles", R.drawable.beatles, R.raw.music1),
    Song("El amor de su vida", "Grupo Frontera, Grupo Firme", R.drawable.beatles, R.raw.music2),
    Song("Yo no se mañana", "Luis Enrique", R.drawable.beatles, R.raw.music2)
)

// ---- PlayerManager ----
object PlayerManager {
    private var mediaPlayer: MediaPlayer? = null
    private var currentSongResId: Int? = null

    fun initialize(context: Context, audioResId: Int, volume: Float) {
        if (mediaPlayer == null || currentSongResId != audioResId) {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer.create(context, audioResId).apply {
                setVolume(volume, volume)
                isLooping = false
            }
            currentSongResId = audioResId
        }
    }

    fun play() = mediaPlayer?.start()
    fun pause() = mediaPlayer?.pause()
    fun stop() = mediaPlayer?.stop()
    fun seekTo(pos: Int) = mediaPlayer?.seekTo(pos)
    fun setVolume(v: Float) = mediaPlayer?.setVolume(v, v)
    fun isPlaying(): Boolean = mediaPlayer?.isPlaying ?: false
    fun getDuration(): Int = mediaPlayer?.duration ?: 1
    fun getCurrentPosition(): Int = mediaPlayer?.currentPosition ?: 0
}

// ---- Composable MusicScreen ----
@Composable
fun MusicScreen(
    onBack: () -> Unit,
    sharedVolume: MutableState<Float>
) {
    val context = LocalContext.current
    var currentSongIndex by remember { mutableStateOf(0) }
    var isPlaying by rememberSaveable { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0f) }

    val currentSong = songList[currentSongIndex]

    // Actualizar volumen
    LaunchedEffect(sharedVolume.value) {
        PlayerManager.setVolume(sharedVolume.value)
    }

    // Actualizar progreso
    LaunchedEffect(isPlaying) {
        while (isPlaying && PlayerManager.isPlaying()) {
            progress = PlayerManager.getCurrentPosition().toFloat() / PlayerManager.getDuration()
            if (progress >= 1f) {
                isPlaying = false
                progress = 1f
            }
            delay(200L)
        }
    }

    Scaffold(timeText = { TimeText() }) {
        Image(
            painter = painterResource(id = currentSong.albumImage),
            contentDescription = "Album",
            modifier = Modifier.fillMaxSize().alpha(0.3f),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(currentSong.title, modifier = Modifier.padding(top = 12.dp))
            Text(currentSong.artist, color = Color.Gray)

            Row(
                modifier = Modifier.padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        if (currentSongIndex > 0) {
                            currentSongIndex--
                            progress = 0f
                            PlayerManager.initialize(
                                context,
                                songList[currentSongIndex].audioResId,
                                sharedVolume.value
                            )
                            if (isPlaying) PlayerManager.play()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),
                    modifier = Modifier.padding(end = 10.dp)
                ) {
                    Text("⏮️")
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(60.dp).drawBehind {
                        val stroke = 4.dp.toPx()
                        drawArc(Color.Gray, -90f, 360f, false, style = Stroke(stroke, cap = StrokeCap.Round))
                        drawArc(Color.Cyan, -90f, 360f * progress, false, style = Stroke(stroke, cap = StrokeCap.Round))
                    }
                ) {
                    Button(
                        onClick = {
                            PlayerManager.initialize(context, currentSong.audioResId, sharedVolume.value)
                            if (isPlaying) {
                                isPlaying = false
                                PlayerManager.pause()
                            } else {
                                if (progress >= 1f) {
                                    PlayerManager.seekTo(0)
                                    progress = 0f
                                }
                                isPlaying = true
                                PlayerManager.play()
                            }
                        },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),
                        modifier = Modifier.size(48.dp)
                    ) {
                        val icon = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow
                        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                    }
                }

                Button(
                    onClick = {
                        if (currentSongIndex < songList.size - 1) {
                            currentSongIndex++
                            progress = 0f
                            PlayerManager.initialize(
                                context,
                                songList[currentSongIndex].audioResId,
                                sharedVolume.value
                            )
                            if (isPlaying) PlayerManager.play()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),
                    modifier = Modifier.padding(start = 10.dp)
                ) {
                    Text("⏭️")
                }
            }

            Row {
                Button(
                    onClick = onBack,
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),
                    modifier = Modifier.padding(end = 5.dp)
                ) {
                    Text("← Menú")
                }
            }
        }
    }
}
