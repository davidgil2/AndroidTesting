package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TaskListScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun taskList_addItem_appearsInList() {
        composeTestRule.setContent { TaskListScreen() }
        
        val taskName = "Buy milk"
        composeTestRule.onNodeWithTag("taskInput").performTextInput(taskName)
        composeTestRule.onNodeWithTag("addButton").performClick()
        
        composeTestRule.onNodeWithText(taskName).assertExists()
    }

    @Test
    fun taskList_emptyTask_showsErrorDialog() {
        composeTestRule.setContent { TaskListScreen() }

        // Click en agregar sin escribir nada para activar el diálogo
        composeTestRule.onNodeWithTag("addButton").performClick()

        // Verificamos que el Diálogo aparece usando exclusivamente Compose Testing APIs.
        // Espresso NO debe usarse aquí porque el diálogo es un Composable (AlertDialog).
        composeTestRule.onNodeWithText("Task cannot be empty").assertIsDisplayed()
            
        // Cerramos el diálogo haciendo click en el botón OK
        composeTestRule.onNodeWithText("OK").performClick()
        
        // Verificamos que el diálogo ya no está presente
        composeTestRule.onNodeWithText("Task cannot be empty").assertDoesNotExist()
    }

    @Test
    fun taskList_scroll_toFindItem() {
        composeTestRule.setContent { TaskListScreen() }
        
        for (i in 1..20) {
            composeTestRule.onNodeWithTag("taskInput").performTextInput("Task $i")
            composeTestRule.onNodeWithTag("addButton").performClick()
        }
        
        composeTestRule.onNodeWithText("Task 1").assertExists()
        composeTestRule.onNodeWithTag("taskList").performScrollToNode(hasText("Task 20"))
        composeTestRule.onNodeWithText("Task 20").assertIsDisplayed()
    }
}
