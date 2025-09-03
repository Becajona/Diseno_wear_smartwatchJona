package com.example.diseowear_2.presentation

import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.compose.ui.draw.clip


data class SleepPhase(
    val startMinutes: Int,
    val endMinutes: Int,
    val label: String,
    val color: Color
)

fun calcularTiempoTotalSueño(fases: List<SleepPhase>): Pair<Int, Int> {
    val totalMinutos = fases.sumOf { it.endMinutes - it.startMinutes }
    return Pair(totalMinutos / 60, totalMinutos % 60)
}

fun calcularTiempoPorFase(fases: List<SleepPhase>, faseBuscada: String): Pair<Int, Int> {
    val minutos = fases.filter { it.label == faseBuscada }.sumOf { it.endMinutes - it.startMinutes }
    return Pair(minutos / 60, minutos % 60)
}

@Composable
fun BarraSuenoAjustada(fases: List<SleepPhase>) {
    val inicioMinutos = fases.minOfOrNull { it.startMinutes } ?: 0
    val finMinutos = fases.maxOfOrNull { it.endMinutes } ?: 0
    val duracionTotal = (finMinutos - inicioMinutos).toFloat()
    Canvas(modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(2.dp))) {
        val widthPerMinute = size.width / duracionTotal
        drawRect(color = Color(0xFF2E2E2E), size = size)
        fases.forEach { fase ->
            val startX = (fase.startMinutes - inicioMinutos) * widthPerMinute
            val endX = (fase.endMinutes - inicioMinutos) * widthPerMinute
            drawRect(
                color = fase.color,
                topLeft = Offset(startX, 0f),
                size = androidx.compose.ui.geometry.Size(endX - startX, size.height)
            )
        }
    }
}

@Composable
fun Sueño(
    onExit: () -> Unit
) {
    val fases = listOf(
        SleepPhase(300, 360, "Sueño ligero", Color(0xFF90CAF9)),
        SleepPhase(360, 660, "Sueño profundo", Color(0xFF6A1B9A))
    )

    val totalSueño = calcularTiempoTotalSueño(fases)
    val tiempoLigero = calcularTiempoPorFase(fases, "Sueño ligero")
    val tiempoProfundo = calcularTiempoPorFase(fases, "Sueño profundo")

    val horasPorDia = mapOf(
        "Lun" to 6.5f, "Mar" to 7.2f, "Mié" to 6.8f, "Jue" to 7.5f,
        "Vie" to 8.0f, "Sáb" to 9.2f, "Dom" to 8.5f
    )
    val promedio = horasPorDia.values.average()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) {
                detectDragGestures { _, dragAmount ->
                    val (_, dragY) = dragAmount
                    if (dragY > 20) {
                        onExit()
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 20.dp)
                .clip(RoundedCornerShape(30.dp)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    "Tiempo dormido",
                    style = MaterialTheme.typography.caption1,
                    color = Color(0xFF8000FF)
                )
            }
            item {
                Card(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "${totalSueño.first}h ${totalSueño.second}min",
                            style = MaterialTheme.typography.caption1,
                            color = Color.White
                        )
                        Text(
                            "Objetivo: 8hrs",
                            style = MaterialTheme.typography.caption1,
                            color = Color.LightGray
                        )
                    }
                }
            }
            item {
                Card(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .background(Color(0xFF90CAF9), CircleShape)
                                )
                                Text(
                                    "${tiempoLigero.first}h ${tiempoLigero.second}min",
                                    style = MaterialTheme.typography.caption1,
                                    color = Color.White
                                )
                                Text(
                                    "Ligero",
                                    style = MaterialTheme.typography.caption1,
                                    color = Color.Gray
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .background(Color(0xFF6A1B9A), CircleShape)
                                )
                                Text(
                                    "${tiempoProfundo.first}h ${tiempoProfundo.second}min",
                                    style = MaterialTheme.typography.caption1,
                                    color = Color.White
                                )
                                Text(
                                    "Profundo",
                                    style = MaterialTheme.typography.caption1,
                                    color = Color.Gray
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(40.dp)
                        ) {
                            BarraSuenoAjustada(fases)
                        }
                    }
                }
            }
            item {
                Card(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(
                            "Sueño semanal",
                            style = MaterialTheme.typography.caption1,
                            color = Color.White
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(70.dp)
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.Bottom
                        ) {
                            horasPorDia.forEach { (dia, horas) ->
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(
                                        modifier = Modifier
                                            .width(25.dp)
                                            .height((horas * 6).dp)
                                            .background(
                                                if (horas >= 8) Color(0xFF9C27B0)
                                                else if (horas >= 7) Color(0xFFDAB0FF)
                                                else Color(0xFFF44336),
                                                shape = RoundedCornerShape(4.dp)
                                            )
                                    )
                                    Text(
                                        "%.1f".format(horas),
                                        color = Color.White,
                                        fontSize = 10.sp
                                    )
                                    Text(dia, color = Color.White, fontSize = 10.sp)
                                }
                            }
                        }
                        Text(
                            "Promedio: %.1f hrs".format(promedio),
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}