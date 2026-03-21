package com.fadi.mathapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

// ViewModel class for the Math App with variables to manage the game state and logic.
class GameViewModel : ViewModel() {

    // MutableStateFlow object to hold the current game state.
    private val _uiState = MutableStateFlow(GameUiState())
    // Immutable StateFlow object to expose the current game state to the UI.
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    // Variables to manage the game state and logic.
    var inputTotalQuestions by mutableStateOf("")
        private set

    var selectedOperation by mutableStateOf("+")
        private set

    var inputUserAnswer by mutableStateOf("")
        private set

    // Functions to update the game state and logic.
    fun updateInputTotalQuestions(newInput: String) {
        inputTotalQuestions = newInput
    }

    fun updateSelectedOperation(newOperation: String) {
        selectedOperation = newOperation
    }

    fun updateUserAnswer(newInput: String) {
        inputUserAnswer = newInput
    }

    // Functions to start and reset the game.
    fun startGame() {
        val questionsCount = inputTotalQuestions.toIntOrNull() ?: 0
        _uiState.update { currentState ->
            currentState.copy(
                totalQuestions = questionsCount,
                selectedOperation = selectedOperation,
                questionsCount = 0,
                correctAnswers = 0,
                wrongAnswers = 0,
                isGameOver = false
            )
        }
        generateNewQuestion()
    }

    // Function to check the user's answer and update the game state.
    fun checkAnswer() {
        val userAnswer = inputUserAnswer.toIntOrNull()
        val correctAnswer = calculateCorrectAnswer()

        _uiState.update { currentState ->
            val isCorrect = userAnswer == correctAnswer
            currentState.copy(
                correctAnswers = if (isCorrect) currentState.correctAnswers + 1 else currentState.correctAnswers,
                wrongAnswers = if (!isCorrect) currentState.wrongAnswers + 1 else currentState.wrongAnswers
            )
        }
        inputUserAnswer = ""
        generateNewQuestion()
    }

    // Function to calculate the correct answer based on the current game state.
    private fun calculateCorrectAnswer(): Int {
        val state = _uiState.value
        return when (state.selectedOperation) {
            "+" -> state.firstNum + state.secondNum
            "-" -> state.firstNum - state.secondNum
            "×" -> state.firstNum * state.secondNum
            else -> 0
        }
    }

    // Function to reset the game state and variables.
    fun resetGame() {
        inputTotalQuestions = ""
        inputUserAnswer = ""
        selectedOperation = "+"
        _uiState.value = GameUiState()
    }

    // Function to generate a new question and update the game state.
    private fun generateNewQuestion() {
        _uiState.update { currentState ->
            if (currentState.questionsCount < currentState.totalQuestions) {
                val num1 = Random.nextInt(1, 31)
                val num2 = Random.nextInt(1, 31)

                currentState.copy(
                    questionsCount = currentState.questionsCount + 1,
                    firstNum = num1,
                    secondNum = num2
                )
            } else {
                currentState.copy(isGameOver = true)
            }
        }
    }

    // Extension property to check if the input is valid for the game.
    val isInputValid: Boolean
        get() = (inputTotalQuestions.toIntOrNull() ?: 0) > 0
}