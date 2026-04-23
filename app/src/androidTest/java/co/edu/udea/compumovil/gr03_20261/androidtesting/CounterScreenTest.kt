package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class CounterScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun counter_initialValueIsZero() {
        composeTestRule.setContent { CounterScreen() }
        composeTestRule.onNodeWithTag("countText").assertTextEquals("Count: 0")
    }

    @Test
    fun counter_increment_updatesText() {
        composeTestRule.setContent { CounterScreen() }
        
        composeTestRule.onNodeWithTag("incrementButton").performClick()
        composeTestRule.onNodeWithTag("incrementButton").performClick()
        
        composeTestRule.onNodeWithTag("countText").assertTextEquals("Count: 2")
    }

    @Test
    fun counter_decrement_updatesText() {
        composeTestRule.setContent { CounterScreen() }
        
        composeTestRule.onNodeWithTag("decrementButton").performClick()
        
        composeTestRule.onNodeWithTag("countText").assertTextEquals("Count: -1")
    }
}
