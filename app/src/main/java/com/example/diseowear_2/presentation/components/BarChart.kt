package com.example.diseowear_2.presentation.components



import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BarChart(
    data: List<Int>,
    labels: List<String>,
    modifier: Modifier = Modifier
) {
    val maxValue = (data.maxOrNull() ?: 1).coerceAtLeast(1)

    val barColor = MaterialTheme.colors.secondary

    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            val count = data.size
            val spacePx = 8.dp.toPx()
            val barWidth = (size.width - spacePx * (count - 1)) / count
            val heightPx = size.height

            data.forEachIndexed { i, value ->
                val h = (value / maxValue.toFloat()) * heightPx
                val xStart = i * (barWidth + spacePx)
                drawRect(
                    color = barColor,
                    topLeft = Offset(xStart, heightPx - h),
                    size = Size(barWidth, h)
                )
            }
        }

        Spacer(Modifier.height(4.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            labels.forEach { lbl ->
                Box(
                    Modifier
                        .weight(1f)
                        .wrapContentHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = lbl, style = MaterialTheme.typography.body2)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BarChartPreview() {
    BarChart(
        data = listOf(10, 20, 30, 40, 50, 60, 70),
        labels = listOf("Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    )
}
