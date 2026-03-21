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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fadi.mathapp.ui.theme.MathAppTheme

// composable function to display the start screen
@Composable
fun StartHomeScreen(
    totalQuestions: String,
    selectedOperation: String,
    isInputValid: Boolean,
    modifier: Modifier = Modifier,
    onInputChange: (String) -> Unit = {},
    onOperationChange: (String) -> Unit = {},
    onGameStart: () -> Unit = {},
) {
    // display the start screen
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
    ) {
        // title and subtitle
        Text(
            text = "Math Challenger",
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = "Challenge your brain!",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(48.dp))

        // ask user for input
        OutlinedTextField(
            value = totalQuestions,
            onValueChange = onInputChange,
            label = { Text("How many questions?") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(0.8f),
            shape = MaterialTheme.shapes.medium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // choose operation
        Text(
            text = "Choose Operation",
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // filter chip to choose operation
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            val operations = listOf("+", "-", "×")
            operations.forEach { op ->
                ElevatedFilterChip(
                    selected = selectedOperation == op,
                    onClick = { onOperationChange(op) },
                    label = { 
                        Text(
                            text = op,
                            fontSize = 18.sp,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) 
                    }
                )
            }
        }

        // start game button
        Button(
            onClick = onGameStart,
            enabled = isInputValid,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Icon(
                Icons.Default.PlayArrow,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text("START GAME", style = MaterialTheme.typography.titleMedium)
        }
    }
}

// preview of the start screen
@Preview(showBackground = true)
@Composable
fun StartScreenPreview() {
    MathAppTheme {
        StartHomeScreen(
            totalQuestions = "10",
            selectedOperation = "+",
            isInputValid = true,
        )
    }
}