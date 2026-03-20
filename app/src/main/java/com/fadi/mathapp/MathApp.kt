package com.fadi.mathapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.fadi.mathapp.ui.screens.StartHomeScreen

enum class MathGameScreen() {
    Start,
    Questions,
    Results
}

@Composable
fun MathApp(
    viewModel: GameViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    // Get current back stack entry
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Get the name of the current screen
    val currentScreen = MathGameScreen.valueOf(
        backStackEntry?.destination?.route ?: MathGameScreen.Start.name
    )

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        val uiState by viewModel.uiState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = MathGameScreen.Start.name,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {
            composable(route = MathGameScreen.Start.name) {
                // reset view model on screen load
                LaunchedEffect(Unit) {
                    viewModel.resetGame()
                }

                StartHomeScreen(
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
            // Add other screens as needed later
            composable(route = MathGameScreen.Questions.name) {
                // Questions screen placeholder
            }
            composable(route = MathGameScreen.Results.name) {
                // Results screen placeholder
            }
        }
    }
}