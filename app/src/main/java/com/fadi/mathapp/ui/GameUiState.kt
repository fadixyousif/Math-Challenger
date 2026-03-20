package com.fadi.mathapp.ui

data class GameUiState(
    val questionsCount: Int = 0,
    val selectedOperation: String = "+",
    val totalQuestions: Int = 0,
    val firstNum: Int = 0,
    val secondNum: Int = 0,
    val correctAnswers: Int = 0,
    val wrongAnswers: Int = 0,
    val isGameOver: Boolean = false,
)