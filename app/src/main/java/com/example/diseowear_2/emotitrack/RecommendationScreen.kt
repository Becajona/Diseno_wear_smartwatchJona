package com.example.diseowear_2.emotitrack

//package com.example.diseowear_2.presentation.emotitrack

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.Scaffold
import com.example.diseowear_2.viewmodel.EmotionViewModel

@Composable
fun RecommendationScreen(
    viewModel: EmotionViewModel,
    onNavigateBreathing: () -> Unit
) {
    val recommendation = viewModel.getRecommendation()

    val stressColor = when (viewModel.stressLevel) {
        in 0..3 -> Color(0xFF00E676)
        in 4..6 -> Color(0xFFFFEB3B)
        else -> Color(0xFFFF5252)
    }

    Scaffold {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "💡 Tu recomendación",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = stressColor,
                textAlign = TextAlign.Center
            )
            Text(
                text = "¡Cuida tu bienestar!",
                fontSize = 10.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
            Box(
                modifier = Modifier
                    .widthIn(max = 150.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF2D2F31).copy(alpha = 0.7f),
                                Color(0xFF2D2F31).copy(alpha = 0.95f)
                            )
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 12.dp)
            ) {
                Text(
                    text = recommendation,
                    fontSize = 12.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            }

            Button(
                onClick = onNavigateBreathing,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = stressColor,
                    contentColor = Color.Black
                ),
                modifier = Modifier
                    .width(120.dp)
                    .height(39.dp)
                    .shadow(3.dp, RoundedCornerShape(50))
            ) {
                Text(
                    text = "Practicar respiración",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}