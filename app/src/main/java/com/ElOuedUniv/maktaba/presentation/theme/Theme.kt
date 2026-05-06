package com.ElOuedUniv.maktaba.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = AuroraPrimary,
    secondary = AuroraSecondary,
    tertiary = AuroraTertiary,
    background = AuroraBackground,
    surface = AuroraBackground,
    surfaceContainerLowest = Color(0xFFFEFCFF),
    surfaceContainerHigh = AuroraSurface,
    primaryContainer = AuroraPrimarySoft,
    secondaryContainer = Color(0xFFFFEEF8),
    tertiaryContainer = Color(0xFFFFF2DA),
    onPrimary = Color.White,
    onSecondary = AuroraText,
    onTertiary = AuroraText,
    onBackground = AuroraText,
    onSurface = AuroraText,
    onSurfaceVariant = AuroraTextSoft,
    outlineVariant = AuroraBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFB8A8FF),
    secondary = Color(0xFFFFB6E5),
    tertiary = Color(0xFFFFD8A8),
    background = Color(0xFF120F25),
    surface = Color(0xFF120F25),
    surfaceContainerLowest = Color(0xFF0C091A),
    surfaceContainerHigh = Color(0xFF1D1738),
    primaryContainer = Color(0xFF2A2154),
    secondaryContainer = Color(0xFF42213A),
    tertiaryContainer = Color(0xFF4A341C),
    onPrimary = Color(0xFF120F25),
    onSecondary = Color(0xFF120F25),
    onTertiary = Color(0xFF120F25),
    onBackground = Color(0xFFF5F2FF),
    onSurface = Color(0xFFF5F2FF),
    onSurfaceVariant = Color(0xFFC8C2E5),
    outlineVariant = Color(0xFF3A335C)
)

@Composable
fun MaktabaTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
