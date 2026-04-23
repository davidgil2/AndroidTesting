package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun CalculatorScreen() {
    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableDoubleStateOf(0.0) }
    var operation by remember { mutableStateOf("") }
    var isNewNumber by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = display,
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).testTag("calcDisplay")
        )

        val buttons = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("0", "C", "=", "+")
        )

        buttons.forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                row.forEach { char ->
                    Button(
                        onClick = {
                            when {
                                char in "0".."9" -> {
                                    if (isNewNumber) {
                                        display = char
                                        isNewNumber = false
                                    } else {
                                        display += char
                                    }
                                }
                                char == "C" -> {
                                    display = "0"
                                    firstNumber = 0.0
                                    operation = ""
                                    isNewNumber = true
                                }
                                char == "=" -> {
                                    val secondNumber = display.toDoubleOrNull() ?: 0.0
                                    val result = when (operation) {
                                        "+" -> firstNumber + secondNumber
                                        "-" -> firstNumber - secondNumber
                                        "*" -> firstNumber * secondNumber
                                        "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else 0.0
                                        else -> secondNumber
                                    }
                                    display = result.toString()
                                    isNewNumber = true
                                }
                                else -> {
                                    firstNumber = display.toDoubleOrNull() ?: 0.0
                                    operation = char
                                    isNewNumber = true
                                }
                            }
                        },
                        modifier = Modifier.padding(4.dp).testTag("btn$char")
                    ) {
                        Text(char)
                    }
                }
            }
        }
    }
}
