package com.example.diseowear_2.presentation


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material.MaterialTheme
import kotlinx.coroutines.delay
import kotlin.math.roundToInt
import kotlin.random.Random

@Composable
fun SimuladorPasosScreen(onBack: () -> Unit) {
    var steps by remember { mutableStateOf(0) }
    var running by remember { mutableStateOf(false) }
    val history = remember { mutableStateListOf<Int>() }

    LaunchedEffect(running) {
        if (running) {
            steps = 0
            history.clear()
            while (running) {
                delay(500L)
                val inc = Random.nextInt(1, 5)
                steps += inc
                history += inc
            }
        }
    }

    when {
        !running && steps == 0 -> InitialView(onStart = { running = true }, onBack = onBack)
        running -> SimulationView(steps = steps, onToggle = { running = !running })
        else -> SummaryView(
            steps = steps,
            history = history,
            onRestart = { running = true },
            onBack = onBack
        )
    }
}

@Composable
private fun InitialView(onStart: () -> Unit, onBack: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.AutoMirrored.Filled.DirectionsRun,
                contentDescription = null,
                tint = Color(0xFFCDFF44),
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text("Pasos", fontSize = 14.sp, color = Color.White)
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = onStart,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFAED581),
                    contentColor = Color.Black
                )
            ) {
                Text("▶ Iniciar", fontSize = 12.sp)
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = onBack,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFF90CAF9),
                    contentColor = Color.Black
                )
            ) {
                Text("← Menú", fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun SimulationView(steps: Int, onToggle: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.AutoMirrored.Filled.DirectionsRun,
                contentDescription = null,
                tint = Color(0xFFCDFF44),
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text("$steps pasos", fontSize = 20.sp, color = Color.White)
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = onToggle,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFFF8A65),
                    contentColor = Color.Black
                )
            ) {
                Text("■ Detener", fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun SummaryView(
    steps: Int,
    history: List<Int>,
    onRestart: () -> Unit,
    onBack: () -> Unit
) {
    val calories = (steps * 0.04).roundToInt()

    ScalingLazyColumn(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        item {
            Icon(
                Icons.AutoMirrored.Filled.DirectionsRun,
                contentDescription = null,
                tint = Color(0xFFCDFF44),
                modifier = Modifier.size(32.dp)
            )
        }
        item { Text("¡Buen trabajo!", fontSize = 16.sp, color = MaterialTheme.colors.primary) }
        item { Text("Total: $steps pasos", fontSize = 14.sp, color = Color.White) }
        item { Text("~ $calories kcal quemadas", fontSize = 12.sp, color = Color.LightGray) }
        item { Spacer(Modifier.height(8.dp)) }
        item { Text("Historial de incrementos:", fontSize = 12.sp, color = Color.LightGray) }
        items(history) { inc ->
            Text("• +$inc", fontSize = 10.sp, color = Color.LightGray)
        }
        item {
            Spacer(Modifier.height(12.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = onRestart,
                    modifier = Modifier.size(64.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFAED581),
                        contentColor = Color.Black
                    )
                ) {
                    Text("▶", fontSize = 14.sp)
                }
                Button(
                    onClick = onBack,
                    modifier = Modifier.size(64.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF90CAF9),
                        contentColor = Color.Black
                    )
                ) {
                    Text("←", fontSize = 14.sp)
                }
            }
        }
    }
}
