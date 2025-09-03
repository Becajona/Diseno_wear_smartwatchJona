package com.example.diseowear_2.viewmodel

//package com.example.diseowear_2.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import java.time.LocalDateTime
import java.util.UUID // ID único


data class EmotionRecord(
    val id: String = UUID.randomUUID().toString(),
    val emotion: String,
    val stressLevel: Int,
    val hr: Int,
    val hrv: Int,
    val tip: String,
    val timestamp: LocalDateTime
)

class EmotionViewModel : ViewModel() {

    var selectedEmotion by mutableStateOf("")
    var stressLevel by mutableStateOf(0)
    var hr by mutableStateOf(0)
    var hrv by mutableStateOf(0)
    var tip by mutableStateOf("")
    var emotionHistory = mutableStateListOf<EmotionRecord>()

    private val tips = mapOf(
        "bajo" to listOf(
            "Sigue así, mantén la calma.",
            "Disfruta este momento tranquilo."
        ),
        "medio" to listOf(
            "Haz una pausa para respirar.",
            "Enfócate en algo positivo."
        ),
        "alto" to listOf(
            "Haz respiración profunda.",
            "Tómate un descanso y relájate."
        )
    )

    fun simulateHRV() {
        when (selectedEmotion) {
            "Feliz" -> {
                hr = (60..75).random()
                hrv = (60..80).random()
                stressLevel = (1..3).random()
            }
            "Calmado" -> {
                hr = (55..70).random()
                hrv = (70..90).random()
                stressLevel = (1..2).random()
            }
            "Neutral" -> {
                hr = (70..80).random()
                hrv = (40..60).random()
                stressLevel = (3..4).random()
            }
            "Ansioso" -> {
                hr = (90..120).random()
                hrv = (20..40).random()
                stressLevel = (7..9).random()
            }
            "Frustrado" -> {
                hr = (85..110).random()
                hrv = (25..45).random()
                stressLevel = (6..8).random()
            }
            "Triste" -> {
                hr = (70..85).random()
                hrv = (30..50).random()
                stressLevel = (4..6).random()
            }
            else -> {
                hr = (70..80).random()
                hrv = (40..60).random()
                stressLevel = (4..6).random()
            }
        }

        tip = when {
            stressLevel <= 3 -> tips["bajo"]!!.random()
            stressLevel in 4..6 -> tips["medio"]!!.random()
            else -> tips["alto"]!!.random()
        }
    }

    fun selectEmotion(emotion: String) {
        selectedEmotion = emotion
        simulateHRV()
        emotionHistory.add(
            EmotionRecord(
                emotion = emotion,
                stressLevel = stressLevel,
                hr = hr,
                hrv = hrv,
                tip = tip,
                timestamp = LocalDateTime.now()
            )
        )
    }

    fun getRecommendation(): String {
        return tip
    }

    fun getEmojiForEmotion(): String {
        return when (selectedEmotion) {
            "Feliz" -> "😀"
            "Ansioso" -> "😰"
            "Frustrado" -> "😡"
            "Triste" -> "😢"
            "Calmado" -> "😌"
            "Neutral" -> "🙂"
            else -> "🙂"
        }
    }

    fun isEmotionContradictory(): Boolean {
        return when (selectedEmotion) {
            "Feliz" -> stressLevel > 5
            "Calmado" -> stressLevel > 4
            "Neutral" -> stressLevel > 6
            else -> false
        }
    }

    fun clearHistory() {
        emotionHistory.clear()
    }

    fun removeEmotionRecord(record: EmotionRecord) {
        emotionHistory.remove(record)
    }
}