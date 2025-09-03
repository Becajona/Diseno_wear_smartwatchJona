package com.example.diseowear_2.emotitrack

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Scaffold
import com.example.diseowear_2.viewmodel.EmotionViewModel
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun EmotionHistoryScreen(
    viewModel: EmotionViewModel,
    onBack: () -> Unit
) {
    val listState = rememberScalingLazyListState()
    val formatter = DateTimeFormatter.ofPattern("HH:mm")

    Scaffold(
        positionIndicator = { PositionIndicator(scalingLazyListState = listState) }
    ) {
        ScalingLazyColumn(
            state = listState,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 8.dp)
        ) {
            if (viewModel.emotionHistory.isEmpty()) {
                item {
                    Text(
                        "Sin historial",
                        color = Color.White,
                        fontSize = 14.sp
                    )
                }
            } else {
                items(
                    count = viewModel.emotionHistory.size,
                    key = { index -> viewModel.emotionHistory[index].id }
                ) { index ->
                    val record = viewModel.emotionHistory[index]
                    val emotionColor = when (record.stressLevel) {
                        in 0..3 -> Color(0xFF00E676)
                        in 4..6 -> Color(0xFFFFEB3B)
                        else -> Color(0xFFFF5252)
                    }

                    val dismissState = rememberDismissState(
                        confirmStateChange = {
                            if (it == DismissValue.DismissedToEnd || it == DismissValue.DismissedToStart) {
                                viewModel.removeEmotionRecord(record)
                            }
                            true
                        }
                    )

                    SwipeToDismiss(
                        state = dismissState,
                        directions = setOf(
                            DismissDirection.EndToStart,
                            DismissDirection.StartToEnd
                        ),
                        background = {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFFF5252)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar",
                                    tint = Color.White
                                )
                            }
                        },
                        dismissContent = {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth(0.85f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFF2D2F31))
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = "${record.timestamp.format(formatter)}  •  Nivel: ${record.stressLevel}",
                                    fontSize = 12.sp,
                                    color = emotionColor
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "HR: ${record.hr} | HRV: ${record.hrv}",
                                    fontSize = 11.sp,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "💡 Tip: ${record.tip}",
                                    fontSize = 10.sp,
                                    color = Color.LightGray
                                )
                            }
                        }
                    )
                }
            }

            item {
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = { viewModel.clearHistory() },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFCDFF44),
                        contentColor = Color.Black
                    )
                ) {
                    Text("Borrar Todo")
                }
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = { onBack() },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFCDFF44),
                        contentColor = Color.Black
                    )
                ) {
                    Text("Volver")
                }
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}