package sk.voltik.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import sk.voltik.R

/** Space Grotesk (OFL, assets/licenses) pre nadpisy a výsledky; text ostáva v systémovom písme kvôli čitateľnosti. */
val SpaceGrotesk = FontFamily(Font(R.font.space_grotesk_medium, FontWeight.Medium), Font(R.font.space_grotesk_bold, FontWeight.Bold))

private val base = Typography()
private fun TextStyle.grotesk(weight: FontWeight = FontWeight.Bold) = copy(fontFamily = SpaceGrotesk, fontWeight = weight)

val VoltikTypography = base.copy(
    displayLarge = base.displayLarge.grotesk(), displayMedium = base.displayMedium.grotesk(), displaySmall = base.displaySmall.grotesk(),
    headlineLarge = base.headlineLarge.grotesk(), headlineMedium = base.headlineMedium.grotesk(), headlineSmall = base.headlineSmall.grotesk(),
    titleLarge = base.titleLarge.grotesk(),
)
