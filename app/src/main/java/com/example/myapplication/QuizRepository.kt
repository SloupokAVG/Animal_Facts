package com.example.myapplication

object QuizRepository {
    fun getQuestions(): List<Question> {
        return listOf(
            Question(
                id = 1,
                factText = "У какого животного отпечатки пальцев практически неотличимы от человеческих?",
                imageResId = R.drawable.ic_launcher_foreground,
                options = listOf("Шимпанзе", "Коала", "Енот", "Лемур"),
                correctAnswerIndex = 1,
                explanation = "Отпечатки пальцев коалы настолько похожи на человеческие, что их сложно различить даже под микроскопом."
            ),
            Question(
                id = 2,
                factText = "Какое морское существо имеет три сердца и голубую кровь?",
                imageResId = R.drawable.ic_launcher_foreground,
                options = listOf("Дельфин", "Осьминог", "Акула", "Морской конек"),
                correctAnswerIndex = 1,
                explanation = "У осьминога два сердца перекачивают кровь через жабры, а третье — по всему телу."
            ),
            Question(
                id = 3,
                factText = "Какая птица умеет летать задом наперед?",
                imageResId = R.drawable.ic_launcher_foreground,
                options = listOf("Стриж", "Колибри", "Зимородок", "Ласточка"),
                correctAnswerIndex = 1,
                explanation = "Благодаря особому строению крыльев колибри — единственная птица, способная летать хвостом вперед."
            ),
            Question(
                id = 4,
                factText = "Какое животное не умеет прыгать?",
                imageResId = R.drawable.ic_launcher_foreground,
                options = listOf("Бегемот", "Слон", "Носорог", "Медведь"),
                correctAnswerIndex = 1,
                explanation = "Слоны — единственные млекопитающие, которые физически не могут подпрыгнуть всеми четырьмя ногами от земли."
            ),
            Question(
                id = 5,
                factText = "Какого цвета кожа у белого медведя под белой шерстью?",
                imageResId = R.drawable.ic_launcher_foreground,
                options = listOf("Розовая", "Белая", "Черная", "Серая"),
                correctAnswerIndex = 2,
                explanation = "Кожа белого медведя черного цвета — это помогает лучше поглощать солнечное тепло, а шерсть на самом деле прозрачная."
            )
        )
    }
}
