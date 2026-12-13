package com.example.myapplication

data class Question(
    val id: Int,
    val animalName: String,        // Название животного (для энциклопедии и вариантов ответа)
    val factText: String,          // Описание для угадывания (среда обитания, питание, признаки)
    val imageResId: Int,           // Картинка из res/drawable
    val wrongOptions: List<String>,// 3 неправильных варианта (правильный добавится и перемешается автоматически!)
    val explanation: String        // Подробные факты для Энциклопедии
)
