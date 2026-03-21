package com.fadi.mathapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fadi.mathapp.ui.GameUiState
import com.fadi.mathapp.ui.theme.MathAppTheme

// composable function to display the question screen
@Composable
fun QuestionScreen(
    uiState: GameUiState,
    userAnswer: String,
    onAnswerChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {

    // calculate the progress of the quiz
    val progress = if (uiState.totalQuestions > 0) {
        uiState.questionsCount.toFloat() / uiState.totalQuestions
    } else 0f

    // display the question screen
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // display the score
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Correct: ${uiState.correctAnswers}",
                color = Color(0xFF4CAF50),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Wrong: ${uiState.wrongAnswers}",
                color = Color(0xFFF44336),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
        }

        // display the progress bar
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .padding(vertical = 4.dp)
                .clip(RoundedCornerShape(8.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            strokeCap = StrokeCap.Round
        )

        // display the question and answer fields
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // display the the amount of questions answered and the total amount of questions
            Text(
                text = "Question ${uiState.questionsCount} of ${uiState.totalQuestions}",
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(32.dp))

            // display the question.
            Text(
                text = "${uiState.firstNum} ${uiState.selectedOperation} ${uiState.secondNum} = ?",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                fontSize = 48.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            // textfield to enter the user's answer
            OutlinedTextField(
                value = userAnswer,
                onValueChange = onAnswerChange,
                label = { Text("Your Answer") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { 
                        if (userAnswer.isNotEmpty()) {
                            onSubmit() 
                        }
                    }
                ),
                modifier = Modifier.fillMaxWidth(0.8f),
                textStyle = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(32.dp))

            // button to submit the answer
            Button(
                onClick = onSubmit,
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(56.dp),
                shape = MaterialTheme.shapes.large,
                enabled = userAnswer.isNotEmpty()
            ) {
                Text("NEXT", style = MaterialTheme.typography.titleMedium)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // button to cancel the quiz
            TextButton(onClick = onCancel) {
                Text(
                    text = "Cancel Quiz",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

// preview of the question screen
@Preview(showBackground = true)
@Composable
fun QuestionScreenPreview() {
    MathAppTheme {
        QuestionScreen(
            uiState = GameUiState(
                questionsCount = 1,
                totalQuestions = 10,
                firstNum = 12,
                secondNum = 5,
                selectedOperation = "+",
                correctAnswers = 3,
                wrongAnswers = 1
            ),
            userAnswer = "",
            onAnswerChange = {},
            onSubmit = {},
            onCancel = {}
        )
    }
}