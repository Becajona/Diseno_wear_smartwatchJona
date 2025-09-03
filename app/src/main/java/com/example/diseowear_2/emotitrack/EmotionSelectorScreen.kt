package com.example.diseowear_2.emotitrack

//package com.example.diseowear_2.presentation.emotitrack

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import com.example.diseowear_2.viewmodel.EmotionViewModel

@Composable
fun EmotionSelectorScreen(
    viewModel: EmotionViewModel,
    onNavigateRecommendation: () -> Unit,
    onBack: () -> Unit
) {
    val listState = rememberScalingLazyListState()
    var showDialog by remember { mutableStateOf(false) }

    val emotions = listOf(
        "Feliz" to Icons.Filled.SentimentSatisfied,
        "Ansioso" to Icons.Filled.DirectionsRun,
        "Frustrado" to Icons.Filled.SentimentDissatisfied,
        "Triste" to Icons.Filled.SentimentVeryDissatisfied,
        "Calmado" to Icons.Filled.Mood,
        "Neutral" to Icons.Filled.SentimentNeutral
    )

    Scaffold(
        positionIndicator = { PositionIndicator(scalingLazyListState = listState) }
    ) {
        ScalingLazyColumn(
            state = listState,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectDragGestures { _, dragAmount ->
                        val (_, dragY) = dragAmount
                        if (dragY > 20) {
                            onBack()
                        }
                    }
                }
        ) {
            items(emotions) { (emotion, icon) ->
                Chip(
                    label = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = Color.Yellow
                            )
                            Text(emotion, color = Color.White, fontSize = 14.sp)
                        }
                    },
                    onClick = {
                        viewModel.selectEmotion(emotion)
                        if (viewModel.isEmotionContradictory()) {
                            showDialog = true
                        } else {
                            onNavigateRecommendation()
                        }
                    },
                    colors = ChipDefaults.chipColors(
                        backgroundColor = Color(0xFF2D2F31),
                        contentColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth(0.8f)
                )
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Inconsistencia detectada") },
            text = { Text("Los datos de pulso y HRV no coinciden con la emoción seleccionada. ¿Deseas continuar?") },
            confirmButton = {
                Button(
                    onClick = {
                        showDialog = false
                        onNavigateRecommendation()
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Yellow,
                        contentColor = Color.Black
                    )
                ) {
                    Text("Sí")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDialog = false },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Gray,
                        contentColor = Color.White
                    )
                ) {
                    Text("No")
                }
            }
        )
    }
}