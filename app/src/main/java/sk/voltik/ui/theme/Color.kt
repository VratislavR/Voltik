package sk.voltik.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

// Farby podľa tlačeného ťaháka: kráľovská modrá + limetková, svetlomodré rámčeky vzorcov. Odôvodnenie v docs/DESIGN.md.
val VoltikLight = lightColorScheme(
    primary = Color(0xFF0038A5), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE9F0FA), onPrimaryContainer = Color(0xFF001A41),
    secondary = Color(0xFF4A6400), onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFC8E63C), onSecondaryContainer = Color(0xFF141F00),
    tertiary = Color(0xFF006E26), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF89FA9A), onTertiaryContainer = Color(0xFF002106),
    error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF3F5F9), onBackground = Color(0xFF121619),
    surface = Color(0xFFF3F5F9), onSurface = Color(0xFF121619),
    surfaceVariant = Color(0xFFE1E2EC), onSurfaceVariant = Color(0xFF4A5260),
    outline = Color(0xFF757780), outlineVariant = Color(0xFFC4C6D0),
    surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFFFFFFF), surfaceContainerHigh = Color(0xFFFFFFFF),
    surfaceContainerHighest = Color(0xFFE2E7EF),
)

val VoltikDark = darkColorScheme(
    primary = Color(0xFFB3C5FF), onPrimary = Color(0xFF002B75),
    primaryContainer = Color(0xFF16336E), onPrimaryContainer = Color(0xFFDCE4FF),
    secondary = Color(0xFFB2D131), onSecondary = Color(0xFF253500),
    secondaryContainer = Color(0xFF374B00), onSecondaryContainer = Color(0xFFCDEB5A),
    tertiary = Color(0xFF6DDD81), onTertiary = Color(0xFF003910),
    tertiaryContainer = Color(0xFF005319), onTertiaryContainer = Color(0xFF89FA9A),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF0F1318), onBackground = Color(0xFFE6EAF0),
    surface = Color(0xFF0F1318), onSurface = Color(0xFFE6EAF0),
    surfaceVariant = Color(0xFF44474F), onSurfaceVariant = Color(0xFFC4C6D0),
    outline = Color(0xFF8E9099), outlineVariant = Color(0xFF44474F),
    surfaceContainerLowest = Color(0xFF1A1F26), surfaceContainerLow = Color(0xFF1A1F26),
    surfaceContainer = Color(0xFF1E232A), surfaceContainerHigh = Color(0xFF222831),
    surfaceContainerHighest = Color(0xFF34343A),
)

/** Podklad farebných ilustrácií: svetlý aj v tmavej téme, aby čierne čipy a káble ostali viditeľné. */
val androidx.compose.material3.ColorScheme.artTile: Color
    get() = if (surface.luminance() < 0.5f) Color(0xFFDCE3EE) else Color(0xFFEEF2F8)

/** Výrazné karty (Pokračuj, výsledok): v svetlej téme kráľovská modrá, v tmavej tmavomodrá, aby text mal kontrast. */
val androidx.compose.material3.ColorScheme.hero: Color
    get() = if (surface.luminance() < 0.5f) Color(0xFF16336E) else primary
val androidx.compose.material3.ColorScheme.onHero: Color
    get() = if (surface.luminance() < 0.5f) Color(0xFFFFFFFF) else onPrimary
