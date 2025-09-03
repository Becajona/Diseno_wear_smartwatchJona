package com.example.diseowear_2.viewmodel



import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

class ExpenseViewModel : ViewModel() {

    // ✅ Lista de días de la semana
    val diasSemana = listOf("Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom")

    // ✅ Estado: total general del día
    var totalHoy by mutableStateOf(0)
        private set

    // ✅ Estado: texto de entrada
    var inputText by mutableStateOf("")
        private set

    // ✅ Estado: día seleccionado (por defecto el actual)
    var diaSeleccionado by mutableStateOf(
        LocalDate.now()
            .dayOfWeek
            .getDisplayName(TextStyle.SHORT, Locale("es"))
            .replace(".", "")
    )
        private set

    // ✅ Estado: gastos por cada día
    val gastosPorDia = mutableStateMapOf<String, Int>().apply {
        diasSemana.forEach { put(it, 0) }
    }

    // ✅ Lista de valores rápidos
    val quickValues = listOf(10, 20, 30, 40, 50, 70, 100, 150)

    // --- Funciones ---

    // Actualiza el texto filtrando solo números
    fun onInputChange(nuevo: String) {
        inputText = nuevo.filter { it.isDigit() }
    }

    // Cambia el día seleccionado
    fun selectDia(nuevoDia: String) {
        diaSeleccionado = nuevoDia
    }

    // Agrega gasto usando el input manual
    fun agregarGastoManual() {
        val monto = inputText.toIntOrNull() ?: 0
        totalHoy += monto
        gastosPorDia[diaSeleccionado] = (gastosPorDia[diaSeleccionado] ?: 0) + monto
        inputText = ""
    }


    // Agrega gasto usando los chips rápidos
    fun agregarGastoRapido(monto: Int) {
        totalHoy += monto
        gastosPorDia[diaSeleccionado] = (gastosPorDia[diaSeleccionado] ?: 0) + monto
    }

    // Reinicia todos los gastos de la semana
    fun resetSemana() {
        totalHoy = 0
        diasSemana.forEach { gastosPorDia[it] = 0 }
    }
}
