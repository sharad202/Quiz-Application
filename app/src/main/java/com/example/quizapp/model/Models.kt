package com.example.quizapp.model

enum class Difficulty { EASY, MEDIUM, HARD }

data class Category(
    val id: String,
    val name: String
)

data class AnswerOption(
    val id: String,
    val text: String
)

data class Question(
    val id: String,
    val categoryId: String,
    val difficulty: Difficulty,
    val text: String,
    val options: List<AnswerOption>,
    val correctOptionId: String
)

data class QuizSettings(
    val categoryId: String?,
    val difficulty: Difficulty?,
    val numQuestions: Int
)

data class QuizProgress(
    val questionIndex: Int,
    val selectedOptionId: String? = null,
    val isAnswered: Boolean = false
)

data class QuizResult(
    val totalQuestions: Int,
    val correctCount: Int
) {
    val scorePercent: Int get() = if (totalQuestions == 0) 0 else ((correctCount * 100.0) / totalQuestions).toInt()
}


