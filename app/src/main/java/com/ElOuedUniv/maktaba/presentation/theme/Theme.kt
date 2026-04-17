package com.ElOuedUniv.maktaba.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = LightPink,
    secondary = LightBlue,
    tertiary = LightPink,
    background = Color.DarkGray,
    surface = Color.DarkGray,
    onPrimary = SoftWhite,
    onBackground = SoftWhite,
    onSurface = SoftWhite,
    onSurfaceVariant = SoftWhite.copy(alpha = 0.7f),
    primaryContainer = LightPinkDark,
    onPrimaryContainer = SoftWhite
)

private val LightColorScheme = lightColorScheme(
    primary = LightPink,
    secondary = LightBlue,
    tertiary = LightPink,
    background = SoftWhite,
    surface = SoftWhite,
    onPrimary = Color.DarkGray,
    onBackground = Color.DarkGray,
    onSurface = Color.DarkGray,
    onSurfaceVariant = Color.DarkGray.copy(alpha = 0.7f),
    primaryContainer = LightPink.copy(alpha = 0.2f),
    onPrimaryContainer = Color.DarkGray
)

@Composable
fun MaktabaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Set dynamicColor to false by default so our pastel theme always applies
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = Shapes,
        typography = Typography,
        content = content
    )
}