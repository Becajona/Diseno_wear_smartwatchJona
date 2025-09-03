package com.example.diseowear_2.emotitrack

//package com.example.diseowear_2.presentation.emotitrack

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.tooling.preview.devices.WearDevices
import androidx.compose.ui.tooling.preview.Preview
import com.example.diseowear_2.viewmodel.EmotionViewModel

@Composable
fun StressBarChartScreen(viewModel: EmotionViewModel) {
    val history = viewModel.emotionHistory.takeLast(10)

    val maxStress = 10f
    val barHeights = history.map { record ->
        val stress = record.stressLevel.coerceIn(0, 10).toFloat()
        animateFloatAsState(
            targetValue = stress / maxStress,
            label = "barHeightAnim"
        ).value
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(10.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Tendencia",
            fontSize = 14.sp,
            color = Color.White
        )

        Canvas(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(100.dp)
        ) {
            val barWidth = size.width / (history.size * 1.5f)
            val maxHeight = size.height

            history.forEachIndexed { index, record ->
                val stress = record.stressLevel.coerceIn(0, 10).toFloat()
                val animatedHeight = barHeights[index] * maxHeight

                val brush = when (stress.toInt()) {
                    in 1..3 -> Brush.verticalGradient(
                        colors = listOf(Color(0xFF69F0AE), Color(0xFF00E676))
                    )
                    in 4..6 -> Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFF176), Color(0xFFFFEB3B))
                    )
                    else -> Brush.verticalGradient(
                        colors = listOf(Color(0xFFFF8A80), Color(0xFFFF5252))
                    )
                }

                drawRoundRect(
                    brush = brush,
                    topLeft = Offset(
                        x = index * barWidth * 1.5f,
                        y = maxHeight - animatedHeight
                    ),
                    size = androidx.compose.ui.geometry.Size(
                        width = barWidth,
                        height = animatedHeight
                    ),
                    cornerRadius = CornerRadius(10f)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Niveles",
                fontSize = 10.sp,
                color = Color.LightGray
            )
            Spacer(Modifier.height(4.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendItem(color = Color(0xFF00E676), label = "Bajo (1–3)")
                LegendItem(color = Color(0xFFFFEB3B), label = "Medio (4–6)")
            }
            Spacer(Modifier.height(4.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendItem(color = Color(0xFFFF5252), label = "Alto (7–10)")
            }
        }
    }
}

@Composable
fun LegendItem(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(color = color, shape = CircleShape)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            fontSize = 9.sp,
            color = Color.White
        )
    }
}

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun StressBarChartScreenPreview() {
    val fakeVM = EmotionViewModel().apply {
        repeat(10) { selectEmotion("Ansioso") }
    }
    StressBarChartScreen(viewModel = fakeVM)
}