package sk.voltik

import android.graphics.Bitmap
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.hasImeAction
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import sk.voltik.calc.Basics
import sk.voltik.content.Diagnostics
import sk.voltik.ui.CalculatorScreen
import sk.voltik.ui.DetailScaffold
import sk.voltik.ui.MapScreen
import sk.voltik.ui.VoltikApp
import sk.voltik.ui.theme.VoltikTheme
import java.io.File
import androidx.compose.ui.unit.dp

/** Náhľady hlavných obrazoviek (docs/screenshots). Zároveň overujú, že sa obrazovky vykreslia bez pádu. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w360dp-h800dp-xxhdpi")
class ScreenshotTest {
    @get:Rule val rule = createComposeRule()

    private val app get() = RuntimeEnvironment.getApplication()
    private fun catalog() = Catalog(app.assets.open("tahak.md").bufferedReader().use { it.readText() })

    private fun shoot(name: String, dark: Boolean = false, content: @Composable () -> Unit) {
        rule.setContent { VoltikTheme(darkTheme = dark) { content() } }
        rule.waitForIdle()
        val dir = File("../docs/screenshots").apply { mkdirs() }
        File(dir, "$name.png").outputStream().use { rule.onRoot().captureToImage().asAndroidBitmap().compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    private fun store() = Store(app).apply { if (!disclaimerAccepted.value) acceptDisclaimer() }

    @Test fun home() = shoot("01-kalkulacky") { VoltikApp(catalog(), store()) }

    @Test fun ohm() {
        shoot("02-ohmov-zakon") { DetailScaffold(Basics.ohm.title, false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { CalculatorScreen(Basics.ohm) } } }
        enter("U: nezadané", "12")
        enter("R: nezadané", "4k7")
        rule.onNodeWithText("Zobraziť postup výpočtu").performClick()
        rule.waitForIdle()
        File("../docs/screenshots/02-ohmov-zakon.png").outputStream().use { rule.onRoot().captureToImage().asAndroidBitmap().compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    // Blikajúci kurzor v dialógu by test nikdy nenechal „ustáliť sa“, preto hodiny posúvame ručne.
    private fun enter(tile: String, value: String) {
        rule.mainClock.autoAdvance = false
        rule.onNodeWithContentDescription(tile).performClick()
        repeat(5) { rule.mainClock.advanceTimeByFrame(); org.robolectric.Shadows.shadowOf(android.os.Looper.getMainLooper()).idle() }
        rule.onNode(hasSetTextAction() and hasImeAction(androidx.compose.ui.text.input.ImeAction.Done)).performTextInput(value)
        repeat(5) { rule.mainClock.advanceTimeByFrame(); org.robolectric.Shadows.shadowOf(android.os.Looper.getMainLooper()).idle() }
        rule.onNodeWithText("OK").performClick()
        repeat(5) { rule.mainClock.advanceTimeByFrame(); org.robolectric.Shadows.shadowOf(android.os.Looper.getMainLooper()).idle() }
        rule.mainClock.autoAdvance = true
    }

    @Test fun colorCode() = shoot("08-farebny-kod") {
        DetailScaffold(sk.voltik.calc.Codes.resistorColors.title, false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { CalculatorScreen(sk.voltik.calc.Codes.resistorColors) } }
    }

    @Test fun divider() {
        val c = Basics.all.first { it.modes.any { m -> m.schematic != null && m.fields.any { f -> f.id == "RL" } } }
        shoot("09-delic") { DetailScaffold(c.title, false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { CalculatorScreen(c) } } }
        enter("U: nezadané", "24"); enter("R1: nezadané", "10k"); enter("R2: nezadané", "4k7")
        rule.waitForIdle()
        File("../docs/screenshots/09-delic.png").outputStream().use { rule.onRoot().captureToImage().asAndroidBitmap().compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    @Test fun led() {
        val c = sk.voltik.calc.Electronics.led
        shoot("10-led") { DetailScaffold(c.title, false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { CalculatorScreen(c) } } }
        enter("U: nezadané", "12")
        rule.waitForIdle()
        File("../docs/screenshots/10-led.png").outputStream().use { rule.onRoot().captureToImage().asAndroidBitmap().compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    @Test fun filter() {
        val c = sk.voltik.calc.Electronics.filters
        shoot("11-filter") { DetailScaffold(c.title, false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { CalculatorScreen(c) } } }
        enter("R: nezadané", "1k"); enter("C: nezadané", "10n")
        rule.waitForIdle()
        File("../docs/screenshots/11-filter.png").outputStream().use { rule.onRoot().captureToImage().asAndroidBitmap().compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    @OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
    @Test fun icons() = shoot("12-ikony") {
        androidx.compose.material3.Surface {
            androidx.compose.foundation.layout.FlowRow(androidx.compose.ui.Modifier.padding(sk.voltik.ui.theme.Spacing.m), horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(sk.voltik.ui.theme.Spacing.s), verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(sk.voltik.ui.theme.Spacing.s)) {
                sk.voltik.ui.Art.entries.forEach { sk.voltik.ui.ArtIcon(it, 56.dp) }
            }
        }
    }

    @Test fun darkHome() = shoot("13-zoznam-tmava", dark = true) { VoltikApp(catalog(), store()) }

    @Test fun dark() = shoot("03-ubytok-tmava", dark = true) {
        DetailScaffold("Úbytok napätia na vedení", true, {}, {}) { CalculatorScreen(sk.voltik.calc.Installations.voltageDrop) }
    }

    @Test fun map() = shoot("04-diagnostika") { DetailScaffold(Diagnostics.diode.title, false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { MapScreen(Diagnostics.diode) } } }

    @Test @Config(fontScale = 2f) fun largeFont() = shoot("05-velke-pismo") { VoltikApp(catalog(), store()) }

    @Test fun table() = shoot("06-tabulka") { DetailScaffold("Radenie vypínačov", false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { sk.voltik.ui.DocView(sk.voltik.content.Tables.switches) } } }

    @Test fun quiz() {
        shoot("07-kviz") { DetailScaffold(sk.voltik.content.Quiz.revision.title, false, {}, {}) { p -> androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.padding(p)) { sk.voltik.ui.QuizScreen(sk.voltik.content.Quiz.revision, store()) } } }
        rule.onNodeWithText("A) 2,3 Ω").performClick()
        rule.waitForIdle()
        File("../docs/screenshots/07-kviz.png").outputStream().use { rule.onRoot().captureToImage().asAndroidBitmap().compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    @Test fun disclaimer() = shoot("00-uvod") { VoltikApp(catalog(), Store(app)) }
}
