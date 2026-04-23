package co.edu.udea.compumovil.gr03_20261.androidtesting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.udea.compumovil.gr03_20261.androidtesting.ui.theme.AndroidTestingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidTestingTheme {
                var currentScreen by remember { mutableStateOf("Menu") }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            "Menu" -> MainMenu { currentScreen = it }
                            "Counter" -> CounterScreen()
                            "Login" -> LoginScreen()
                            "Tasks" -> TaskListScreen()
                            "Calculator" -> CalculatorScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainMenu(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Select a Feature to Test:", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { onNavigate("Counter") }, modifier = Modifier.fillMaxWidth()) {
            Text("Counter")
        }
        Button(onClick = { onNavigate("Login") }, modifier = Modifier.fillMaxWidth()) {
            Text("Fake Login")
        }
        Button(onClick = { onNavigate("Tasks") }, modifier = Modifier.fillMaxWidth()) {
            Text("Task List")
        }
        Button(onClick = { onNavigate("Calculator") }, modifier = Modifier.fillMaxWidth()) {
            Text("Basic Calculator")
        }
    }
}
