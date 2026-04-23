package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class CalculatorScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calculator_additionFlow_updatesDisplay() {
        composeTestRule.setContent { CalculatorScreen() }
        
        // 5 + 3 = 8
        composeTestRule.onNodeWithTag("btn5").performClick()
        composeTestRule.onNodeWithTag("btn+").performClick()
        composeTestRule.onNodeWithTag("btn3").performClick()
        composeTestRule.onNodeWithTag("btn=").performClick()
        
        composeTestRule.onNodeWithTag("calcDisplay").assertTextEquals("8.0")
    }

    @Test
    fun calculator_clearButton_resetsState() {
        composeTestRule.setContent { CalculatorScreen() }
        
        composeTestRule.onNodeWithTag("btn9").performClick()
        composeTestRule.onNodeWithTag("btnC").performClick()
        
        composeTestRule.onNodeWithTag("calcDisplay").assertTextEquals("0")
    }

    @Test
    fun calculator_multiDigit_updatesDisplay() {
        composeTestRule.setContent { CalculatorScreen() }
        
        composeTestRule.onNodeWithTag("btn1").performClick()
        composeTestRule.onNodeWithTag("btn2").performClick()
        composeTestRule.onNodeWithTag("btn3").performClick()
        
        composeTestRule.onNodeWithTag("calcDisplay").assertTextEquals("123")
    }
}
