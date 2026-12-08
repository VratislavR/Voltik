package sk.voltik.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Značkové farby Voltíka: modrá (elektrina, dôvera) + jantárová (energia, upozornenie). Odôvodnenie v docs/DESIGN.md.
val VoltikLight = lightColorScheme(
    primary = Color(0xFF1B4F9C), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD8E2FF), onPrimaryContainer = Color(0xFF001A41),
    secondary = Color(0xFF775A00), onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFDF9E), onSecondaryContainer = Color(0xFF261A00),
    tertiary = Color(0xFF006E26), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF89FA9A), onTertiaryContainer = Color(0xFF002106),
    error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
    background = Color(0xFFFAF9FD), onBackground = Color(0xFF1A1B20),
    surface = Color(0xFFFAF9FD), onSurface = Color(0xFF1A1B20),
    surfaceVariant = Color(0xFFE1E2EC), onSurfaceVariant = Color(0xFF44474F),
    outline = Color(0xFF757780), outlineVariant = Color(0xFFC4C6D0),
    surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFF4F3F7),
    surfaceContainer = Color(0xFFEEEDF1), surfaceContainerHigh = Color(0xFFE9E7EC),
    surfaceContainerHighest = Color(0xFFE3E2E6),
)

val VoltikDark = darkColorScheme(
    primary = Color(0xFFADC6FF), onPrimary = Color(0xFF002E69),
    primaryContainer = Color(0xFF004494), onPrimaryContainer = Color(0xFFD8E2FF),
    secondary = Color(0xFFF8BD2A), onSecondary = Color(0xFF3F2E00),
    secondaryContainer = Color(0xFF5B4300), onSecondaryContainer = Color(0xFFFFDF9E),
    tertiary = Color(0xFF6DDD81), onTertiary = Color(0xFF003910),
    tertiaryContainer = Color(0xFF005319), onTertiaryContainer = Color(0xFF89FA9A),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF121318), onBackground = Color(0xFFE3E2E9),
    surface = Color(0xFF121318), onSurface = Color(0xFFE3E2E9),
    surfaceVariant = Color(0xFF44474F), onSurfaceVariant = Color(0xFFC4C6D0),
    outline = Color(0xFF8E9099), outlineVariant = Color(0xFF44474F),
    surfaceContainerLowest = Color(0xFF0D0E13), surfaceContainerLow = Color(0xFF1A1B21),
    surfaceContainer = Color(0xFF1E1F25), surfaceContainerHigh = Color(0xFF292A2F),
    surfaceContainerHighest = Color(0xFF34343A),
)
