package co.edu.udea.compumovil.gr03_20261.androidtesting

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.runner.screenshot.BasicScreenCaptureProcessor
import androidx.test.runner.screenshot.Screenshot
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.HashSet

@RunWith(AndroidJUnit4::class)
class ScreenshotTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun takeScreenshotOfMainMenu() {
        // Usamos onActivity para obtener la instancia de la actividad actual
        activityRule.scenario.onActivity { activity ->
            // Captura la pantalla de la actividad
            val capture = Screenshot.capture(activity)
            
            // Configuramos el procesador para guardar la imagen
            val processors = HashSet<androidx.test.runner.screenshot.ScreenCaptureProcessor>()
            processors.add(BasicScreenCaptureProcessor())
            
            capture.apply {
                name = "main_menu_espresso"
                process(processors)
            }
        }
    }
}
