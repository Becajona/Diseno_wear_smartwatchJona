package com.example.diseowear_2.presentation.components



import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.Text

@Composable
fun QuickValueChips(
    quickValues: List<Int>,
    onQuickValueSelected: (Int) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(quickValues) { value ->
            Chip(
                onClick = { onQuickValueSelected(value) },
                label = { Text("+$value") }
            )
        }
    }
}
