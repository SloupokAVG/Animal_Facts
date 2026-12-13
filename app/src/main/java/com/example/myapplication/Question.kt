package com.example.myapplication

data class Question(
    val id: Int,
    val factText: String,          // Текст вопроса или факта
    val imageResId: Int,           // Картинка из папки res/drawable
    val options: List<String>,     // 4 варианта ответа
    val correctAnswerIndex: Int,   // Номер правильного ответа (0, 1, 2 или 3)
    val explanation: String        // Пояснение после ответа
)
