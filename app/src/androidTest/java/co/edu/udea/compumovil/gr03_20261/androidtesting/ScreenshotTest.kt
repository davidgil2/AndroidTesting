package co.edu.udea.compumovil.gr03_20261.androidtesting

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.runner.screenshot.BasicScreenCaptureProcessor
import androidx.test.runner.screenshot.Screenshot
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.HashSet

@RunWith(AndroidJUnit4::class)
class ScreenshotTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun captureAndVerifyScreenshot() {
        activityRule.scenario.onActivity { activity ->
            // 1. Capturar pantalla actual
            val capture = Screenshot.capture(activity)
            val currentBitmap = capture.bitmap

            // 2. Guardar la captura actual para referencia futura
            val processors = HashSet<androidx.test.runner.screenshot.ScreenCaptureProcessor>()
            processors.add(BasicScreenCaptureProcessor())
            capture.apply {
                name = "last_run_screenshot"
                process(processors)
            }

            // 3. Cargar imagen de referencia (Golden Image) desde Assets
            val context = InstrumentationRegistry.getInstrumentation().context
            val inputStream = try {
                context.assets.open("golden_screenshot.png")
            } catch (e: Exception) {
                null
            }

            if (inputStream != null) {
                val goldenBitmap = BitmapFactory.decodeStream(inputStream)
                
                // 4. Comparar
                val isSame = compareBitmaps(currentBitmap, goldenBitmap)
                
                assertTrue("La interfaz de usuario actual no coincide con la imagen de referencia", isSame)
            } else {
                // Ahora el test FALLA si no existe la imagen de referencia
                fail("ERROR: No se encontró 'golden_screenshot.png' en la carpeta assets del proyecto. " +
                     "Descarga 'last_run_screenshot.png' del emulador y ponla en src/androidTest/assets/")
            }
        }
    }

    private fun compareBitmaps(b1: Bitmap, b2: Bitmap): Boolean {
        if (b1.width != b2.width || b1.height != b2.height) return false
        
        for (y in 0 until b1.height) {
            for (x in 0 until b1.width) {
                if (b1.getPixel(x, y) != b2.getPixel(x, y)) return false
            }
        }
        return true
    }
}
