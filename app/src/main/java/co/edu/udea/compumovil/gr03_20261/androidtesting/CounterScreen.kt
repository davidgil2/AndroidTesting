package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun CounterScreen() {
    var count by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Count: $count",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.testTag("countText")
        )
        Row {
            Button(
                onClick = { count-- },
                modifier = Modifier.padding(8.dp).testTag("decrementButton")
            ) {
                Text("Decrement")
            }
            Button(
                onClick = { count++ },
                modifier = Modifier.padding(8.dp).testTag("incrementButton")
            ) {
                Text("Increment")
            }
        }
    }
}
