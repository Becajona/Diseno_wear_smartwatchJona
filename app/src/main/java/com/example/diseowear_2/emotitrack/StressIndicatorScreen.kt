package com.example.diseowear_2.emotitrack

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.Scaffold
import androidx.wear.tooling.preview.devices.WearDevices
import com.airbnb.lottie.compose.*
import com.example.diseowear_2.viewmodel.EmotionViewModel

@Composable
fun StressIndicatorScreen(
    viewModel: EmotionViewModel,
    onNavigateSelector: () -> Unit = {}
) {
    val animatedStress by animateFloatAsState(
        targetValue = viewModel.stressLevel.toFloat(),
        label = "Stress Level Animation"
    )

    val infiniteTransition = rememberInfiniteTransition()
    val rotatingAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4000, easing = LinearEasing)
        )
    )

    val stressSweep = (animatedStress / 10f) * 360f

    val stressColor = when (viewModel.stressLevel) {
        in 0..3 -> Color(0xFF00E676)
        in 4..6 -> Color(0xFFFFEB3B)
        else -> Color(0xFFFF5252)
    }

    val animationRes = when (viewModel.selectedEmotion) {
        "Feliz" -> com.example.diseowear_2.R.raw.happy_face
        "Ansioso" -> com.example.diseowear_2.R.raw.ansious_face
        "Frustrado" -> com.example.diseowear_2.R.raw.frustrated_face
        "Triste" -> com.example.diseowear_2.R.raw.sad_face
        "Calmado" -> com.example.diseowear_2.R.raw.calm_face
        else -> com.example.diseowear_2.R.raw.neutral_face
    }

    Scaffold {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Canvas(Modifier.size(180.dp)) {
                    drawArc(
                        color = Color.DarkGray,
                        startAngle = -90f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = 16f)
                    )
                }

                Canvas(Modifier.size(180.dp)) {
                    drawArc(
                        color = stressColor,
                        startAngle = -90f,
                        sweepAngle = stressSweep,
                        useCenter = false,
                        style = Stroke(width = 16f)
                    )
                }

                Canvas(Modifier.size(200.dp).rotate(rotatingAngle)) {
                    drawArc(
                        color = stressColor.copy(alpha = 0.3f),
                        startAngle = -90f,
                        sweepAngle = 40f,
                        useCenter = false,
                        style = Stroke(width = 4f)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    AnimatedEmojiFace(animationRes)

                    Text(
                        text = "${viewModel.stressLevel}/10",
                        color = stressColor,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = "Emoción: ${viewModel.selectedEmotion}",
                color = Color.White,
                fontSize = 14.sp
            )

            Text(
                text = "HR: ${viewModel.hr} bpm | HRV: ${viewModel.hrv}",
                color = Color.LightGray,
                fontSize = 12.sp
            )

            Text(
                text = viewModel.tip,
                color = stressColor,
                fontSize = 12.sp
            )

            Button(
                onClick = onNavigateSelector,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = stressColor,
                    contentColor = Color.Black
                ),
                shape = CircleShape,
                modifier = Modifier.fillMaxWidth(0.6f)
            ) {
                Text("Cambiar emoción")
            }
        }
    }
}

@Composable
fun AnimatedEmojiFace(animationRes: Int) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(animationRes))
    val progress by animateLottieCompositionAsState(
        composition,
        iterations = LottieConstants.IterateForever
    )
    LottieAnimation(
        composition = composition,
        progress = { progress },
        modifier = Modifier.size(80.dp)
    )
}

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun StressIndicatorScreenPreview() {
    val fakeVM = EmotionViewModel().apply {
        selectEmotion("Feliz")
    }
    StressIndicatorScreen(viewModel = fakeVM)
}