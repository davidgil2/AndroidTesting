package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun login_emptyFields_showsErrorMessage() {
        composeTestRule.setContent { LoginScreen() }
        
        composeTestRule.onNodeWithTag("loginButton").performClick()
        
        composeTestRule.onNodeWithTag("loginMessage")
            .assertTextEquals("Error: Fields cannot be empty")
    }

    @Test
    fun login_invalidCredentials_showsErrorMessage() {
        composeTestRule.setContent { LoginScreen() }
        
        composeTestRule.onNodeWithTag("usernameField").performTextInput("wrong")
        composeTestRule.onNodeWithTag("passwordField").performTextInput("wrong")
        composeTestRule.onNodeWithTag("loginButton").performClick()
        
        composeTestRule.onNodeWithTag("loginMessage")
            .assertTextEquals("Error: Invalid credentials")
    }

    @Test
    fun login_correctCredentials_showsSuccessMessage() {
        composeTestRule.setContent { LoginScreen() }
        
        composeTestRule.onNodeWithTag("usernameField").performTextInput("admin")
        composeTestRule.onNodeWithTag("passwordField").performTextInput("1234")
        composeTestRule.onNodeWithTag("loginButton").performClick()
        
        composeTestRule.onNodeWithTag("loginMessage")
            .assertTextEquals("Login Successful")
    }
}
