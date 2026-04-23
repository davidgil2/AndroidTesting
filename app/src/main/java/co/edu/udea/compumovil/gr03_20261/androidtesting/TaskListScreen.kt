package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun TaskListScreen() {
    var taskText by remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf<String>() }
    var showDialog by remember { mutableStateOf(false) }

    // Diálogo de error (Esta es la "segunda ventana" para el test Multi-Window)
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Error") },
            text = { Text("Task cannot be empty") },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("OK")
                }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth()) {
            TextField(
                value = taskText,
                onValueChange = { taskText = it },
                modifier = Modifier.weight(1f).testTag("taskInput"),
                placeholder = { Text("New Task") }
            )
            Button(
                onClick = {
                    if (taskText.isNotBlank()) {
                        tasks.add(taskText)
                        taskText = ""
                    } else {
                        showDialog = true
                    }
                },
                modifier = Modifier.padding(start = 8.dp).testTag("addButton")
            ) {
                Text("Add")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(modifier = Modifier.fillMaxSize().testTag("taskList")) {
            items(tasks) { task ->
                Text(
                    text = task,
                    modifier = Modifier.fillMaxWidth().padding(8.dp).testTag("taskItem")
                )
                HorizontalDivider()
            }
        }
    }
}
