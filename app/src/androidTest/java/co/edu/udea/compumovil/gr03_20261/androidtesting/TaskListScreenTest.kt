package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class TaskListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun taskList_addItem_appearsInList() {
        composeTestRule.setContent { TaskListScreen() }
        
        val taskName = "Buy milk"
        composeTestRule.onNodeWithTag("taskInput").performTextInput(taskName)
        composeTestRule.onNodeWithTag("addButton").performClick()
        
        composeTestRule.onNodeWithText(taskName).assertExists()
    }

    @Test
    fun taskList_scroll_toFindItem() {
        composeTestRule.setContent { TaskListScreen() }
        
        // Add many items to trigger scroll
        for (i in 1..20) {
            composeTestRule.onNodeWithTag("taskInput").performTextInput("Task $i")
            composeTestRule.onNodeWithTag("addButton").performClick()
        }
        
        // Try to find the first and last
        composeTestRule.onNodeWithText("Task 1").assertExists()
        
        // Scroll to the bottom
        composeTestRule.onNodeWithTag("taskList").performScrollToNode(hasText("Task 20"))
        composeTestRule.onNodeWithText("Task 20").assertIsDisplayed()
    }

    @Test
    fun taskList_repeatedElements_allExist() {
        composeTestRule.setContent { TaskListScreen() }
        
        val repeatedTask = "Same task"
        repeat(3) {
            composeTestRule.onNodeWithTag("taskInput").performTextInput(repeatedTask)
            composeTestRule.onNodeWithTag("addButton").performClick()
        }
        
        // Check that there are 3 instances
        composeTestRule.onAllNodesWithText(repeatedTask).assertCountEquals(3)
    }
}
