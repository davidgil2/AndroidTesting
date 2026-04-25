package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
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

    @Test
    fun login_compactScreen_allElementsAreDisplayed() {
        // Simulamos una pantalla pequeña de 320x480 dp
        composeTestRule.setContent {
            Box(modifier = Modifier.size(width = 320.dp, height = 480.dp)) {
                LoginScreen()
            }
        }
        
        // Verificamos que los elementos críticos sean visibles
        composeTestRule.onNodeWithTag("usernameField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("passwordField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("loginButton").assertIsDisplayed()
    }

    @Test
    fun login_landscapeSimulated_elementsAreStillUsable() {
        // Simulamos un modo landscape o tablet ancha
        composeTestRule.setContent {
            Box(modifier = Modifier.size(width = 800.dp, height = 400.dp)) {
                LoginScreen()
            }
        }
        
        // Verificamos que se pueda interactuar correctamente
        composeTestRule.onNodeWithTag("usernameField").performTextInput("user")
        composeTestRule.onNodeWithTag("loginButton").assertHasClickAction()
    }
}
