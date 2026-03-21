package com.fadi.mathapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fadi.mathapp.ui.GameViewModel
import com.fadi.mathapp.ui.screens.QuestionScreen
import com.fadi.mathapp.ui.screens.ResultScreen
import com.fadi.mathapp.ui.screens.StartHomeScreen

// Enum class for navigation screens
enum class MathGameScreen() {
    Start,
    Questions,
    Results
}

// Main composable function for the Math App
@Composable
fun MathApp(
    viewModel: GameViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        val uiState by viewModel.uiState.collectAsState()

        // Handle navigation to Results when game is over
        LaunchedEffect(uiState.isGameOver) {
            if (uiState.isGameOver) {
                navController.navigate(MathGameScreen.Results.name) {
                    popUpTo(MathGameScreen.Start.name)
                }
            }
        }

        // Navigation host for the app
        NavHost(
            navController = navController,
            // set default destination to Start
            startDestination = MathGameScreen.Start.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Start screen composable
            composable(route = MathGameScreen.Start.name) {
                StartHomeScreen(
                    // pass state variables to StartScreen
                    totalQuestions = viewModel.inputTotalQuestions,
                    selectedOperation = viewModel.selectedOperation,
                    isInputValid = viewModel.isInputValid,
                    onInputChange = { viewModel.updateInputTotalQuestions(it) },
                    onOperationChange = { viewModel.updateSelectedOperation(it) },
                    onGameStart = {
                        viewModel.startGame()
                        navController.navigate(MathGameScreen.Questions.name)
                    },
                    modifier = Modifier.padding(24.dp)
                )
            }

            // Questions screen composable
            composable(route = MathGameScreen.Questions.name) {
                QuestionScreen(
                    // pass state variables to QuestionScreen
                    uiState = uiState,
                    userAnswer = viewModel.inputUserAnswer,
                    onAnswerChange = { viewModel.updateUserAnswer(it) },
                    onSubmit = { viewModel.checkAnswer() },
                    onCancel = {
                        viewModel.resetGame()
                        navController.navigate(MathGameScreen.Start.name) {
                            popUpTo(MathGameScreen.Start.name) { inclusive = true }
                        }
                    }
                )
            }

            // Results screen composable
            composable(route = MathGameScreen.Results.name) {
                ResultScreen(
                    // pass state variables to ResultScreen
                    uiState = uiState,
                    onPlayAgain = {
                        viewModel.resetGame()
                        navController.navigate(MathGameScreen.Start.name) {
                            popUpTo(MathGameScreen.Start.name) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}