package sk.voltik.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

// Farby značky doktorelektro: tyrkysová #22B8A7, tmavozelená #0A3A35, oranžová #F58220. Kontrasty v docs/DESIGN.md.
val BrandTeal = Color(0xFF22B8A7)
val BrandInk = Color(0xFF0A3A35)
val BrandOrange = Color(0xFFF58220)

val VoltikLight = lightColorScheme(
    primary = Color(0xFF0B6E64), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD2F1EC), onPrimaryContainer = BrandInk,
    secondary = Color(0xFFA84D00), onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFC48F), onSecondaryContainer = BrandInk,
    tertiary = Color(0xFF006E26), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF89FA9A), onTertiaryContainer = Color(0xFF002106),
    error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF2F6F6), onBackground = Color(0xFF10201E),
    surface = Color(0xFFF2F6F6), onSurface = Color(0xFF10201E),
    surfaceVariant = Color(0xFFDCE6E4), onSurfaceVariant = Color(0xFF475755),
    outline = Color(0xFF6F7E7C), outlineVariant = Color(0xFFC3D0CE),
    surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFFFFFFF), surfaceContainerHigh = Color(0xFFFFFFFF),
    surfaceContainerHighest = Color(0xFFDFE8E6),
    inverseSurface = BrandInk, inverseOnSurface = Color(0xFFFFFFFF),
)

val VoltikDark = darkColorScheme(
    primary = Color(0xFF5FD8C9), onPrimary = Color(0xFF00382F),
    primaryContainer = Color(0xFF0F4F48), onPrimaryContainer = Color(0xFFC9F2EC),
    secondary = Color(0xFFFFB77C), onSecondary = Color(0xFF4A2300),
    secondaryContainer = Color(0xFF7A3A00), onSecondaryContainer = Color(0xFFFFDCC2),
    tertiary = Color(0xFF6DDD81), onTertiary = Color(0xFF003910),
    tertiaryContainer = Color(0xFF005319), onTertiaryContainer = Color(0xFF89FA9A),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF0B1514), onBackground = Color(0xFFE3EEEC),
    surface = Color(0xFF0B1514), onSurface = Color(0xFFE3EEEC),
    surfaceVariant = Color(0xFF3A4A48), onSurfaceVariant = Color(0xFFB9C9C6),
    outline = Color(0xFF849592), outlineVariant = Color(0xFF3A4A48),
    surfaceContainerLowest = Color(0xFF142120), surfaceContainerLow = Color(0xFF142120),
    surfaceContainer = Color(0xFF182725), surfaceContainerHigh = Color(0xFF1D2E2C),
    surfaceContainerHighest = Color(0xFF2A3B39),
)

/** Podklad farebných ilustrácií: svetlý aj v tmavej téme, aby čierne čipy a káble ostali viditeľné. */
val androidx.compose.material3.ColorScheme.artTile: Color
    get() = if (surface.luminance() < 0.5f) Color(0xFFDCE8E6) else Color(0xFFEAF3F1)

/** Výrazné karty (Pokračuj, výsledok): tyrkysová značky s tmavozeleným textom (5 : 1), v tmavej téme tmavotyrkysová s bielym. */
val androidx.compose.material3.ColorScheme.hero: Color
    get() = if (surface.luminance() < 0.5f) Color(0xFF0F4F48) else BrandTeal
val androidx.compose.material3.ColorScheme.onHero: Color
    get() = if (surface.luminance() < 0.5f) Color(0xFFFFFFFF) else BrandInk
