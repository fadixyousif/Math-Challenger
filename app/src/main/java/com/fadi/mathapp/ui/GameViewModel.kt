package com.fadi.mathapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    var inputTotalQuestions by mutableStateOf("")
        private set

    var selectedOperation by mutableStateOf("+")
        private set

    var inputUserAnswer by mutableStateOf("")
        private set

    fun updateInputTotalQuestions(newInput: String) {
        inputTotalQuestions = newInput
    }

    fun updateSelectedOperation(newOperation: String) {
        selectedOperation = newOperation
    }

    fun updateUserAnswer(newInput: String) {
        inputUserAnswer = newInput
    }

    fun startGame() {
        val questionsCount = inputTotalQuestions.toIntOrNull() ?: 0
        _uiState.update { currentState ->
            currentState.copy(
                totalQuestions = questionsCount,
            )
        }
        generateNewQuestion()
    }

    fun resetGame() {
        inputTotalQuestions = ""
        inputUserAnswer = ""
        selectedOperation = "+"
        _uiState.value = GameUiState()
    }

    private fun generateNewQuestion() {
        _uiState.update { currentState ->
            if (currentState.questionsCount < currentState.totalQuestions) {
                currentState.copy(
                    questionsCount = currentState.questionsCount + 1
                )
            } else {
                currentState.copy(isGameOver = true)
            }
        }
    }

    val isInputValid: Boolean
        get() = (inputTotalQuestions.toIntOrNull() ?: 0) > 0
}