package com.fadi.mathapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fadi.mathapp.ui.GameUiState
import com.fadi.mathapp.ui.theme.MathAppTheme

// composable function to display the result screen
@Composable
fun ResultScreen(
    uiState: GameUiState,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier
) {
    // variables to calculate the score and percentage
    val score = uiState.correctAnswers
    val total = uiState.totalQuestions
    val percentage = if (total > 0) (score.toFloat() / total * 100).toInt() else 0

    // variables to display the message and color based on the score
    val (message, color) = when {
        percentage >= 80 -> Pair("Excellent!", Color(0xFF4CAF50))
        percentage >= 50 -> Pair("Good Job!", Color(0xFFFF9800))
        else -> Pair("Keep Practicing!", Color(0xFFF44336))
    }

    // display the result screen
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // display quiz finished message
        Text(
            text = "Quiz Finished",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(24.dp))

        // card to display the score and details
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            )
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // display message if they did good or bad based on message and color saved on variable.
                Text(
                    text = message,
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = color
                )
                
                Spacer(modifier = Modifier.height(16.dp))

                // display score and total questions
                Text(
                    text = "$score / $total",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Black,
                    fontSize = 72.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(24.dp))


                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    // display correct and wrong answers with icons and colors
                    ScoreDetail(
                        label = "Correct",
                        count = uiState.correctAnswers,
                        icon = Icons.Default.CheckCircle,
                        color = Color(0xFF4CAF50)
                    )
                    ScoreDetail(
                        label = "Wrong",
                        count = uiState.wrongAnswers,
                        icon = Icons.Default.Close,
                        color = Color(0xFFF44336)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // button to play again
        Button(
            onClick = onPlayAgain,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Icon(
                Icons.Default.Refresh,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("PLAY AGAIN", style = MaterialTheme.typography.titleMedium)
        }
    }
}

// composable function to display the score details
@Composable
fun ScoreDetail(
    label: String,
    count: Int,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // display icon and count with color
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
        )
    }
}

// preview of the result screen
@Preview(showBackground = true)
@Composable
fun ResultScreenPreview() {
    MathAppTheme {
        ResultScreen(
            uiState = GameUiState(
                correctAnswers = 8,
                wrongAnswers = 2,
                totalQuestions = 10
            ),
            onPlayAgain = {}
        )
    }
}