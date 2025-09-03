package com.example.diseowear_2.presentation




import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.MaterialTheme

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("⚙️ Configuración", fontSize = 16.sp, color = Color(0xFFCDFF44))
        Spacer(modifier = Modifier.height(12.dp))
        Text("Smartwatch: WearOS Simulator", color = Color.White, fontSize = 12.sp)
        Text("Modelo: Pixel Watch", color = Color.White, fontSize = 12.sp)
        Text("Versión: Wear OS 4.0", color = Color.White, fontSize = 12.sp)
        Text("Batería: 80%", color = Color.White, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0xFFCDFF44),
                contentColor = Color.Black
            )
        ) {
            Text("← Menú")
        }
    }
}
