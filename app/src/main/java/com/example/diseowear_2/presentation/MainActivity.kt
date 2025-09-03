package com.example.diseowear_2.presentation

import android.os.Bundle
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.diseowear_2.R
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.foundation.border
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.VolumeUp
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.PedalBike
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.wear.compose.material.*
import com.example.diseowear_2.presentation.theme.DiseñoWEAR_2Theme
import kotlinx.coroutines.delay
import java.time.LocalTime
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material.icons.filled.Timer
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Check
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import kotlin.math.sqrt
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.clickable
import kotlin.Triple
import androidx.compose.material.icons.filled.Refresh
import com.example.diseowear_2.viewmodel.EmotionViewModel

import com.example.diseowear_2.emotitrack.StressIndicatorScreen
import com.example.diseowear_2.emotitrack.EmotionSelectorScreen
import com.example.diseowear_2.emotitrack.RecommendationScreen
import com.example.diseowear_2.emotitrack.BreathingGuideScreen
import com.example.diseowear_2.emotitrack.EmotionHistoryScreen
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.filled.SentimentSatisfied
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.*
import com.example.diseowear_2.emotitrack.StressBarChartScreen
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.TimeText
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.animation.core.tween
import androidx.compose.ui.geometry.center
import androidx.compose.ui.text.font.FontFamily
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin
import androidx.navigation.compose.rememberNavController
import com.example.diseowear_2.presentation.MusicScreen
//import com.example.diseowear_2.presentation.SimuladorPasosScreen
import com.example.diseowear_2.viewmodel.ExpenseViewModel





class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setTheme(android.R.style.Theme_DeviceDefault)
        setContent {
            WearApp()

        }
    }
}

@Composable
fun WearApp() {
    DiseñoWEAR_2Theme {
        val viewModel = remember { EmotionViewModel() }
        var currentScreen by remember { mutableStateOf("watch") }
        val sharedVolume = remember { mutableStateOf(0.5f) }
        val navController = rememberNavController()


        val apps = remember {
            mutableStateListOf(
                Triple(Icons.Default.DirectionsWalk, "Pasos", "Steps"),
                Triple(Icons.Default.FitnessCenter, "Resumen de Entreno", "WorkoutSummary"),
                Triple(Icons.AutoMirrored.Filled.DirectionsRun, "Resumen de Actividad", "ActivitySummary"),
                Triple(Icons.Default.PedalBike, "Ritmo de Carrera", "RunningPace"),
                Triple(Icons.Default.VolumeUp, "Música Visual", "MusicVisual"),

                Triple(Icons.Default.Timer, "Yoga", "YogaSession"),
                Triple(Icons.Default.FitnessCenter, "Peloton", "Peloton"),
                Triple(Icons.Default.Timer, "Velocidad y Distancia", "SpeedDistance"),
                Triple(Icons.Default.FavoriteBorder, "Chat", "Chat"),
                Triple(Icons.Default.Timer, "Calculadora", "Calculadora"),
                Triple(Icons.Default.Timer, "Temporizador", "Temporizador"),
                Triple(Icons.Default.Check, "Control de Estres y Emociones", "EmotiTrackMenu"),
                Triple(Icons.Default.Timer, "IMC", "IMCalculator"),
                Triple(Icons.Default.Timer, "Seguimiento de Sueño", "Sueño"),
                Triple(Icons.Default.VolumeUp, "Reproductor", "MusicScreen"),
                Triple(Icons.AutoMirrored.Filled.DirectionsRun, "Simulador Pasos", "SimuladorPasos"),
                Triple(Icons.Default.AttachMoney, "Gastos", "ExpenseTracker"),
                Triple(Icons.Default.Settings, "Configuración", "Settings")












            )
        }


        val emotiApps = remember {
            mutableStateListOf(
                Triple(Icons.Default.Check, "Indicador Estrés", "StressIndicator"),
                Triple(Icons.Default.FavoriteBorder, "Selector Emoción", "EmotionSelector"),
                Triple(Icons.Default.Timer, "Recomendación", "Recommendation"),
                Triple(Icons.Default.Timer, "Guía Respiración", "BreathingGuide"),
                Triple(Icons.Default.Check, "Historial", "EmotionHistory"),
                Triple(Icons.Default.Favorite, "Tendencia Estrés", "StressBarChart")



            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectDragGestures { _, dragAmount ->
                        val (_, dragY) = dragAmount
                        if (dragY > 10) currentScreen = "watch"
                        else if (dragY < -10) currentScreen = "menu"
                    }
                }
        ) {
            when (currentScreen) {
                "watch" -> AnalogWatchFaceCard()
                "Steps" -> StepsCard(6500, 8000)
                "ActivitySummary" -> ActivitySummaryCard()
                "YogaSession" -> YogaSessionCard()
                "RunningPace" -> RunningPaceCard()
                "MusicVisual" -> MusicCard()
                "Chat" -> ChatCard()
                "WorkoutSummary" -> WorkoutSummaryCard()
                "SpeedDistance" -> SpeedDistanceCard()
                "Peloton" -> PelotonInfoCard()
                "Calculadora" -> Calculadora()
                "Temporizador" -> TemporizadorScreen()
                "IMCalculator" -> IMCalculator()
                "StressBarChart" -> StressBarChartScreen(viewModel)
                "Sueño" -> Sueño { currentScreen = "menu" }


                "MusicScreen" -> MusicScreen(
                    onBack = { navController.popBackStack() },
                    sharedVolume = sharedVolume
                )
                "SimuladorPasos" -> SimuladorPasosScreen(onBack = { currentScreen = "menu" })

                "ExpenseTracker" -> ExpenseTrackerScreen()

                "Settings" -> SettingsScreen(onBack = { currentScreen = "menu" })












                "EmotiTrackMenu" -> EmotiTrackMenu(
                    emotiApps,
                    onAppSelected = { selected ->
                        currentScreen = selected
                    },
                    onBackSwipe = {
                        currentScreen = "menu"
                    }
                )

                "StressIndicator" -> StressIndicatorScreen(viewModel) { currentScreen = "EmotionSelector" }

                "EmotionSelector" -> EmotionSelectorScreen(
                    viewModel = viewModel,
                    onNavigateRecommendation = { currentScreen = "Recommendation" },
                    onBack = { currentScreen = "StressIndicator" }
                )
                "Recommendation" -> RecommendationScreen(viewModel) { currentScreen = "BreathingGuide" }
                "BreathingGuide" -> BreathingGuideScreen(
                    stressLevel = viewModel.stressLevel,
                    onBack = { currentScreen = "StressIndicator" }
                )

                "EmotionHistory" -> EmotionHistoryScreen(viewModel) { currentScreen = "EmotiTrackMenu" }
                "menu" -> AppMenu(apps) { selected ->
                    val index = apps.indexOfFirst { it.third == selected }
                    if (index >= 0) {
                        val item = apps.removeAt(index)
                        apps.add(0, item)
                    }
                    currentScreen = selected
                }
            }
        }
    }
}


@Composable
fun AppMenu(
    apps: List<Triple<ImageVector, String, String>>,
    onAppSelected: (String) -> Unit
) {
    val listState = rememberScalingLazyListState()

    Scaffold(positionIndicator = { PositionIndicator(scalingLazyListState = listState) }) {
        Column(
            modifier = Modifier.fillMaxSize().padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Menú", color = Color(0xFF44F9FF), fontSize = 18.sp)

            ScalingLazyColumn(
                state = listState,
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(apps.size) { index ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .height(48.dp)
                            .clickable { onAppSelected(apps[index].third) }
                            .background(Color(0xFF2D2F31), shape = RoundedCornerShape(50)),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = apps[index].first,
                            contentDescription = apps[index].second,
                            tint = Color(0xFF44F9FF),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(apps[index].second, color = Color.White, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}



/* -------------- RELOJ – PANTALLA PRINCIPAL -------------- */
@Composable
fun AnalogWatchFaceCard(
    steps: Int = 7_500,
    isDarkTheme: Boolean = true
) {
    val time by produceState(initialValue = LocalTime.now()) {
        while (true) {
            value = LocalTime.now()
            delay(1_000)
        }
    }

    val bg        = if (isDarkTheme) Color.Black else Color.White
    val neon      = Color(0xFF44F9FF)
    val dateColor = Color.LightGray
    val white     = if (isDarkTheme) Color.White else Color.Black

    val dateFormatter = remember {
        DateTimeFormatter.ofPattern("MM/dd", Locale.getDefault())
    }
    val dayFormatter = remember {
        DateTimeFormatter.ofPattern("EEE", Locale.getDefault())
    }
    val dateText = LocalDate.now().format(dateFormatter)
    val dayText  = LocalDate.now().format(dayFormatter).uppercase(Locale.getDefault())

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .align(Alignment.CenterStart),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val hour   = "%02d".format(time.hour)
            val minute = "%02d".format(time.minute)
            Text(
                text = hour,
                fontSize = 64.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                color = neon
            )
            Text(
                text = ":",
                fontSize = 64.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                color = neon
            )
            Text(
                text = minute,
                fontSize = 64.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                color = neon
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.TopEnd),
            horizontalAlignment = Alignment.End
        ) {
            Icon(
                imageVector = Icons.Default.BatteryFull,
                contentDescription = "Battery",
                tint = white,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = dateText,
                color = dateColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = dayText,
                color = dateColor,
                fontSize = 10.sp
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 14.dp)
        ) {

            Spacer(Modifier.width(4.dp))

        }

        Text(
            text = "© Jonathan Vega Gomez",
            color = Color.Gray,
            fontSize = 10.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 4.dp)
        )
    }
}



@Composable
fun StepsCard(steps: Int, goal: Int) {
    val animatedProgress by animateFloatAsState(
        targetValue = steps.toFloat() / goal,
        label = "Progress Animation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(220.dp)) {
            val center = Offset(size.width / 2, size.height / 2)
            val radius = size.minDimension / 2.4f

            drawArc(
                color = Color.DarkGray,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(center.x - radius, center.y - radius),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = 16f, cap = StrokeCap.Round)
            )

            drawArc(
                color = Color(0xFF44F9FF),
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress,
                useCenter = false,
                topLeft = Offset(center.x - radius, center.y - radius),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = 16f, cap = StrokeCap.Round)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Steps", color = Color(0xFF44F9FF), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text("$steps", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text("/ $goal", color = Color.Gray, fontSize = 14.sp)
        }
    }
}

@Composable
fun ActivitySummaryCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
            .background(MaterialTheme.colors.background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text("1 run this week", fontSize = 14.sp, color = Color(0xFF44F9FF), fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            CircleIcon(Icons.AutoMirrored.Filled.DirectionsRun, "Run")
            CircleIcon(Icons.Filled.FitnessCenter, "Strength")
            CircleIcon(Icons.Filled.PedalBike, "Bike")
        }
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF2D2F31), contentColor = Color.White),
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.width(80.dp).height(36.dp)
        ) {
            Text("More")
        }
    }
}

@Composable
fun YogaSessionCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Power Yoga", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color(
            0xFF44F9FF
        )
        )
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF44F9FF), contentColor = Color.Black),
            shape = CircleShape,
            modifier = Modifier.width(120.dp).height(48.dp)
        ) {
            Text("Start", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text("Last session 45m", fontSize = 12.sp, color = Color.LightGray)
    }
}

@Composable
fun RunningPaceCard() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.AutoMirrored.Filled.DirectionsRun, contentDescription = "Running Icon", tint = Color(
            0xFF44F9FF
        ), modifier = Modifier.size(36.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text("7:21 / mi", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text("Running", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color(0xFF44F9FF))
    }
}

@Composable
fun CircleIcon(icon: ImageVector, description: String) {
    Box(
        modifier = Modifier.size(48.dp).background(color = Color(0xFF44F9FF), shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = description, tint = Color.Black, modifier = Modifier.size(24.dp))
    }
}

@Composable
fun MusicCard() {
    var isPlaying by remember { mutableStateOf(true) }

    Scaffold {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF44F9FF), Color.Black),
                        center = Offset(0.5f, 0.4f),
                        radius = 500f
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            TimeText(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 4.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "Chef Table Radio",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.White
                    )
                    Text(
                        "Eli Kulp",
                        style = MaterialTheme.typography.caption1,
                        color = Color.LightGray
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        Icons.Default.SkipPrevious,
                        contentDescription = "Prev",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(Modifier.width(24.dp))
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color.Transparent)
                            .border(
                                width = 3.dp,
                                color = Color(0xFF44F9FF),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF44F9FF)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = "PlayPause",
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                    Spacer(Modifier.width(24.dp))
                    Icon(
                        Icons.Default.SkipNext,
                        contentDescription = "Next",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(0.8f)
                ) {
                    Icon(
                        Icons.Default.FavoriteBorder,
                        contentDescription = "Like",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                    Icon(
                        Icons.Default.VolumeUp,
                        contentDescription = "Volume",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ChatCard() {
    val messages = listOf(
        "Hey! Hope it’s going well!",
        "How's your day so far?",
        "Don't forget our meeting!"
    )

    Scaffold {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            TimeText(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 4.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 36.dp, start = 12.dp, end = 12.dp, bottom = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Foto",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color(0xFF44F9FF), CircleShape)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Jessica Roberts",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )
                Text(
                    text = "Tuesday • Now",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp)
                ) {
                    items(messages) { message ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Box(
                                modifier = Modifier
                                    .widthIn(min = 120.dp, max = 180.dp)
                                    .clip(MaterialTheme.shapes.medium)
                                    .background(Color(0xFF44F9FF))
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = message,
                                    color = Color.Black,
                                    fontSize = 13.sp,
                                    lineHeight = 17.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}



@Composable
fun WorkoutSummaryCard() {
    Box(modifier = Modifier.fillMaxSize()) {
        TimeText(modifier = Modifier.align(Alignment.TopCenter))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Text(
                    text = "Great job!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF44F9FF), shape = RoundedCornerShape(16.dp))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = "Timer",
                        tint = Color.Black,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Active time",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Text(
                            text = "45:23",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }

            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF44F9FF), shape = RoundedCornerShape(16.dp))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DirectionsWalk,
                        contentDescription = "Distance",
                        tint = Color.Black,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Distance",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Text(
                            text = "20.6 km",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun SpeedDistanceCard() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "Max Spd",
                    fontSize = 14.sp,
                    color = Color.LightGray
                )
                Text(
                    "46.5",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF44F9FF)
                )
                Text(
                    "mph",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "Distance",
                    fontSize = 14.sp,
                    color = Color.LightGray
                )
                Text(
                    "21.8",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF44F9FF)
                )
                Text(
                    "miles",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }
    }
}


@Composable
fun PelotonInfoCard() {
    val listState = rememberScalingLazyListState()

    Scaffold(
        positionIndicator = {
            PositionIndicator(scalingLazyListState = listState)
        }
    ) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
            }

            item {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .background(Color(0xFFFC0036), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.FitnessCenter,
                        contentDescription = "Peloton Icon",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            item {
                Text(
                    text = "Peloton App:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = Color.White
                )
            }

            item {
                Text(
                    text = "Start a workout on your\nmobile device.",
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    color = Color.LightGray
                )
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
            }

            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Connected",
                        tint = Color(0xFF44F9FF),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Connected",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF44F9FF)
                    )
                }
            }
        }
    }
}

@Composable
fun Calculadora() {
    var caja by remember { mutableStateOf("0") }
    var resultado by remember { mutableStateOf(0.0) }
    var operador by remember { mutableStateOf("") }
    var dato1 by remember { mutableStateOf(0.0) }

    fun PresionarBoton(button: String) {
        when (button) {
            in "0".."9", "." -> {
                if (caja == "0") caja = button else caja += button
            }
            in listOf("/", "*", "-", "+") -> {
                operador = button
                dato1 = caja.toDouble()
                caja = "0"
            }
            "=" -> {
                resultado = when (operador) {
                    "/" -> dato1 / caja.toDouble()
                    "*" -> dato1 * caja.toDouble()
                    "-" -> dato1 - caja.toDouble()
                    "+" -> dato1 + caja.toDouble()
                    else -> 0.0
                }
                caja = resultado.toString()
            }
            "C" -> {
                resultado = 0.0
                caja = "0"
            }
            "+/-" -> {
                resultado = -1.0 * caja.toDouble()
                caja = resultado.toString()
            }
            "x²" -> {
                resultado = caja.toDouble() * caja.toDouble()
                caja = resultado.toString()
            }
            "√" -> {
                resultado = sqrt(caja.toDouble())
                caja = resultado.toString()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2196F3))
            .padding(8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Calculadora",
            color = Color.White,
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = caja,
            color = Color.White,
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyColumn(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            item { Renglones(listOf("7", "8", "9", "/"), ::PresionarBoton) }
            item { Renglones(listOf("4", "5", "6", "*"), ::PresionarBoton) }
            item { Renglones(listOf("1", "2", "3", "-"), ::PresionarBoton) }
            item { Renglones(listOf("0", ".", "=", "+"), ::PresionarBoton) }
            item { Renglones(listOf("C", "+/-", "x²", "√"), ::PresionarBoton) }
        }
    }
}


@Composable
fun Renglones(buttons: List<String>, onClick: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        buttons.forEach { button ->
            Button(
                modifier = Modifier
                    .padding(4.dp)
                    .size(28.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.White,
                    contentColor = Color.Black
                ),
                onClick = { onClick(button) }
            ) {
                Text(text = button)
            }
        }
    }
}


@Composable
fun TemporizadorScreen() {
    var tiempoRestante by remember { mutableStateOf(0) }
    var isRunning by remember { mutableStateOf(false) }
    var tiempoInicial by remember { mutableStateOf(60) }

    val tiempoFormateado = remember(tiempoRestante) {
        val minutos = tiempoRestante / 60
        val segundos = tiempoRestante % 60
        String.format("%02d:%02d", minutos, segundos)
    }

    LaunchedEffect(isRunning) {
        if (isRunning && tiempoRestante > 0) {
            while (tiempoRestante > 0 && isRunning) {
                delay(1000L)
                tiempoRestante--
            }
            if (tiempoRestante == 0) {
                isRunning = false
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) { },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Temporizador",
                color = Color.White,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = tiempoFormateado,
                color = if (tiempoRestante <= 10 && isRunning) Color.Red else Color(0xFF44F9FF),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        if (tiempoRestante == 0) tiempoRestante = tiempoInicial
                        isRunning = !isRunning
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = if (isRunning) Color.Red else Color(0xFF44F9FF),
                        contentColor = Color.Black
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Button(
                    onClick = {
                        isRunning = false
                        tiempoRestante = tiempoInicial
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF424242),
                        contentColor = Color.White
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        tiempoInicial += 60
                        if (!isRunning) tiempoRestante = tiempoInicial
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF424242),
                        contentColor = Color.White
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(32.dp)
                ) {
                    Text("+1m", fontSize = 8.sp)
                }

                Button(
                    onClick = {
                        tiempoInicial += 300
                        if (!isRunning) tiempoRestante = tiempoInicial
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF424242),
                        contentColor = Color.White
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(32.dp)
                ) {
                    Text("+5m", fontSize = 8.sp)
                }

                Button(
                    onClick = {
                        tiempoInicial = maxOf(0, tiempoInicial - 60)
                        if (!isRunning) tiempoRestante = tiempoInicial
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF424242),
                        contentColor = Color.White
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(32.dp)
                ) {
                    Text("-1m", fontSize = 8.sp)
                }
            }
        }
    }
}

@Composable
fun EmotiTrackMenu(
    emotiApps: List<Triple<ImageVector, String, String>>,
    onAppSelected: (String) -> Unit,
    onBackSwipe: () -> Unit
) {
    val listState = rememberScalingLazyListState()

    val YellowColor = Color(0xFF44F9FF)
    val BackgroundColor = Color.Black
    val ContentColor = Color.Black

    val iconsByName = mapOf(
        "Indicador Estrés" to Icons.Default.Favorite,              // ❤️
        "Selector Emoción" to Icons.Default.SentimentSatisfied,   // 😊
        "Recomendación" to Icons.Default.TipsAndUpdates,          // 💡
        "Guía Respiración" to Icons.Default.Air,                  // 🌬️
        "Historial" to Icons.Default.History,                   // 🕒
        "Tendencia Estrés" to Icons.Default.Favorite
    )

    Scaffold(
        positionIndicator = { PositionIndicator(scalingLazyListState = listState) }
    ) {
        ScalingLazyColumn(
            state = listState,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(vertical = 12.dp)
                .pointerInput(Unit) {
                    detectDragGestures { _, dragAmount ->
                        val (_, dragY) = dragAmount
                        if (dragY > 10) onBackSwipe()
                    }
                }
        ) {
            item {
                Text(
                    "CONTROL",
                    color = YellowColor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
            }

            items(emotiApps.size) { index ->
                val name = emotiApps[index].second
                val icon = iconsByName[name] ?: emotiApps[index].first

                Chip(
                    label = {
                        Text(
                            text = name,
                            color = ContentColor,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                    },
                    icon = {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = ContentColor
                        )
                    },
                    colors = ChipDefaults.chipColors(
                        backgroundColor = YellowColor,
                        contentColor = ContentColor
                    ),
                    onClick = { onAppSelected(emotiApps[index].third) },
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .height(48.dp)
                )
            }
        }
    }
}


@Composable
fun IMCalculator() {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var imc by remember { mutableStateOf<Double?>(null) }

    val listState = rememberScalingLazyListState()

    Scaffold(
        positionIndicator = { PositionIndicator(scalingLazyListState = listState) }
    ) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "Calculadora de IMC",
                    color = Color.White,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }
            item {
                OutlinedTextField(
                    value = peso,
                    onValueChange = { peso = it },
                    label = { Text("Peso (kg)", color = Color.White) },
                    singleLine = true,
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = Color.White,
                        focusedBorderColor = Color(0xFF44F9FF),
                        unfocusedBorderColor = Color.Gray,
                        cursorColor = Color(0xFF44F9FF)
                    )
                )
            }
            item { Spacer(modifier = Modifier.height(8.dp)) }
            item {
                OutlinedTextField(
                    value = altura,
                    onValueChange = { altura = it },
                    label = { Text("Altura (m)", color = Color.White) },
                    singleLine = true,
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = Color.White,
                        focusedBorderColor = Color(0xFF44F9FF),
                        unfocusedBorderColor = Color.Gray,
                        cursorColor = Color(0xFF44F9FF)
                    )
                )
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }
            item {
                Button(
                    onClick = {
                        val pesokg = peso.toDoubleOrNull()
                        val alturaM = altura.toDoubleOrNull()
                        imc = if (pesokg != null && alturaM != null && alturaM > 0) {
                            pesokg / (alturaM * alturaM)
                        } else {
                            null
                        }
                    },
                    modifier = Modifier.fillMaxWidth(0.85f),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF44F9FF),
                        contentColor = Color.Black
                    )
                ) {
                    Text("Calcular IMC")
                }
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }
            item {
                Text(
                    text = when {
                        imc == null -> "Ingrese valores válidos"
                        imc!! < 18.5 -> "Bajo peso: %.2f".format(imc)
                        imc!! < 25.0 -> "Peso normal: %.2f".format(imc)
                        imc!! < 30.0 -> "Sobrepeso: %.2f".format(imc)
                        else -> "Obesidad: %.2f".format(imc)
                    },
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}