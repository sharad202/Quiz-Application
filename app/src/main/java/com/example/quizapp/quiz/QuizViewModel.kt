package com.example.quizapp.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizapp.data.InMemoryQuizRepository
import com.example.quizapp.data.QuizRepository
import com.example.quizapp.model.Difficulty
import com.example.quizapp.model.Question
import com.example.quizapp.model.QuizResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface QuizScreenState {
    data object Home : QuizScreenState
    data class Quiz(
        val questions: List<Question>,
        val currentIndex: Int,
        val selectedOptionId: String?,
        val canProceed: Boolean,
        val correctCount: Int
    ) : QuizScreenState
    data class Result(val result: QuizResult) : QuizScreenState
}

class QuizViewModel(
    private val repository: QuizRepository = InMemoryQuizRepository()
) : ViewModel() {

    private val _screenState: MutableStateFlow<QuizScreenState> = MutableStateFlow(QuizScreenState.Home)
    val screenState: StateFlow<QuizScreenState> = _screenState.asStateFlow()

    private var currentQuestions: List<Question> = emptyList()
    private var currentIndex: Int = 0
    private var selectedOptionId: String? = null
    private var correctCount: Int = 0
    private var selectedCategoryId: String? = null
    private var selectedDifficulty: Difficulty? = null
    private var selectedNumQuestions: Int = 5

    fun getCategories() = repository.getCategories()

    fun setCategory(categoryId: String?) { selectedCategoryId = categoryId }
    fun setDifficulty(difficulty: Difficulty?) { selectedDifficulty = difficulty }

    fun startQuiz(categoryId: String? = selectedCategoryId, difficulty: Difficulty? = selectedDifficulty, numQuestions: Int = 5) {
        viewModelScope.launch {
            currentQuestions = repository.getQuestions(categoryId, difficulty, numQuestions)
            currentIndex = 0
            selectedOptionId = null
            correctCount = 0
            _screenState.value = QuizScreenState.Quiz(
                questions = currentQuestions,
                currentIndex = currentIndex,
                selectedOptionId = selectedOptionId,
                canProceed = false,
                correctCount = correctCount
            )
        }
    }

    fun selectOption(optionId: String) {
        selectedOptionId = optionId
        val canProceed = selectedOptionId != null
        _screenState.value = QuizScreenState.Quiz(
            questions = currentQuestions,
            currentIndex = currentIndex,
            selectedOptionId = selectedOptionId,
            canProceed = canProceed,
            correctCount = correctCount
        )
    }

    fun submitAnswerAndNext() {
        val question = currentQuestions.getOrNull(currentIndex) ?: return
        if (selectedOptionId == question.correctOptionId) {
            correctCount += 1
        }
        if (currentIndex + 1 < currentQuestions.size) {
            currentIndex += 1
            selectedOptionId = null
            _screenState.value = QuizScreenState.Quiz(
                questions = currentQuestions,
                currentIndex = currentIndex,
                selectedOptionId = null,
                canProceed = false,
                correctCount = correctCount
            )
        } else {
            _screenState.value = QuizScreenState.Result(
                result = QuizResult(
                    totalQuestions = currentQuestions.size,
                    correctCount = correctCount
                )
            )
        }
    }

    fun restart() {
        _screenState.value = QuizScreenState.Home
        currentQuestions = emptyList()
        currentIndex = 0
        selectedOptionId = null
        correctCount = 0
    }
}


