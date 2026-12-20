package sk.voltik.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

/** Rozostupy v násobkoch 4 dp. */
object Spacing {
    val xs = 4.dp
    val s = 8.dp
    val m = 16.dp
    val l = 24.dp
}

// Dynamické farby (Android 12+) zámerne vypnuté: farby výsledkov (vyhovuje/nevyhovuje) musia mať overený kontrast.
@Composable
fun VoltikTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) VoltikDark else VoltikLight, typography = VoltikTypography, shapes = VoltikShapes, content = content)
}

/** Zaoblenia smeru „Bento“: karty 24 dp, menšie prvky 12–16 dp. */
val VoltikShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp), small = RoundedCornerShape(12.dp), medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp), extraLarge = RoundedCornerShape(28.dp),
)
