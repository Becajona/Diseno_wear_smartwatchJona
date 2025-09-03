package com.example.diseowear_2.emotitrack

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*

@Composable
fun BreathingGuideScreen(
    stressLevel: Int,
    onBack: () -> Unit
) {
    val transition = rememberInfiniteTransition()
    val radius by transition.animateFloat(
        initialValue = 50f,
        targetValue = 90f,
        animationSpec = infiniteRepeatable(
            tween(durationMillis = 4000, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        )
    )

    val inhale = radius > 70f

    val emotionColor = when (stressLevel) {
        in 0..3 -> Color(0xFF00E676)
        in 4..6 -> Color(0xFFFFEB3B)
        else -> Color(0xFFFF5252)
    }

    val backgroundColor = Color.Black
    val textColor = Color.Black

    Scaffold(
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Canvas(Modifier.size(220.dp)) {
                drawCircle(
                    color = emotionColor.copy(alpha = 0.2f),
                    radius = radius + 20f
                )

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            emotionColor,
                            emotionColor.copy(alpha = 0.6f)
                        )
                    ),
                    radius = radius
                )

                drawCircle(
                    color = emotionColor.copy(alpha = 0.3f),
                    radius = radius,
                    style = Stroke(width = 4f)
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = if (inhale) "Inhala" else "Exhala",
                color = emotionColor,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "Mantén la calma, respira profundo",
                color = Color.Gray,
                fontSize = 10.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(14.dp))

            Button(
                onClick = onBack,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = emotionColor,
                    contentColor = textColor
                )
            ) {
                Text(
                    text = "Volver",
                    fontSize = 10.sp
                )
            }
        }
    }
}