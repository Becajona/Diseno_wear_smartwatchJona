package com.example.diseowear_2.presentation


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.diseowear_2.presentation.components.*
import com.example.diseowear_2.viewmodel.ExpenseViewModel
import androidx.compose.ui.unit.sp

@Composable
fun ExpenseTrackerScreen(viewModel: ExpenseViewModel = viewModel()) {

    val listState = rememberScalingLazyListState()

    Scaffold(
        timeText = { TimeText() },
        vignette = { Vignette(VignettePosition.TopAndBottom) }
    ) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            item {
                Text(
                    text = "Total: \$${viewModel.totalHoy}",
                    style = MaterialTheme.typography.title1
                )
            }

            item {
                DaySelector(
                    diasSemana = viewModel.diasSemana,
                    diaSeleccionado = viewModel.diaSeleccionado,
                    onDiaSeleccionado = { viewModel.selectDia(it) }
                )
            }

            item {
                ExpenseInput(
                    value = viewModel.inputText,
                    onValueChange = { viewModel.onInputChange(it) }
                )
            }

            item {
                Button(
                    onClick = { viewModel.agregarGastoManual() },
                    modifier = Modifier.width(100.dp).height(36.dp)
                ) {
                    Text(
                        text = "Agregar",
                        fontSize = 12.sp
                    )
                }
            }

            item {
                QuickValueChips(
                    quickValues = viewModel.quickValues,
                    onQuickValueSelected = { viewModel.agregarGastoRapido(it) }
                )
            }

            item {
                BarChart(
                    data = viewModel.diasSemana.map { viewModel.gastosPorDia[it] ?: 0 },
                    labels = viewModel.diasSemana,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                )
            }

            // ✅ Botón Reiniciar Semana como Chip más pequeño y adaptado a Wear OS
            item {
                Chip(
                    onClick = { viewModel.resetSemana() },
                    label = {
                        Text(
                            text = "Reiniciar",
                            fontSize = 12.sp
                        )
                    },
                    modifier = Modifier.width(100.dp)
                )
            }
        }
    }
}
