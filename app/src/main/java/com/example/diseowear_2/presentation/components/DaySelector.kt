package com.example.diseowear_2.presentation.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.Text
import androidx.compose.ui.unit.dp


@Composable
fun DaySelector(
    diasSemana: List<String>,
    diaSeleccionado: String,
    onDiaSeleccionado: (String) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(diasSemana) { dia ->
            Chip(
                onClick = { onDiaSeleccionado(dia) },
                label = {
                    Text(
                        text = dia + if (dia == diaSeleccionado) " ✓" else ""
                    )
                }
            )
        }
    }
}
