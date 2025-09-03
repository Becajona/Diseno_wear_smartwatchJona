package com.example.diseowear_2.presentation.components



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.MaterialTheme
import androidx.compose.foundation.layout.padding


@Composable
fun ExpenseInput(
    value: String,
    onValueChange: (String) -> Unit
) {
    BasicTextField(
        value = value,
        onValueChange = { nuevo ->
            onValueChange(nuevo.filter { it.isDigit() })
        },
        singleLine = true,
        textStyle = TextStyle(
            fontSize = 18.sp,
            color = MaterialTheme.colors.onSurface
        ),
        modifier = Modifier
            .width(100.dp)
            .background(
                MaterialTheme.colors.surface,
                MaterialTheme.shapes.small
            )
            .padding(6.dp)
    )
}
