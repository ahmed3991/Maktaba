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
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = DeepViolet,
    secondary = ElectricCyan,
    tertiary = NeonGreen,
    background = Abyss,
    surface = DeepSpace,
    onPrimary = White,
    onBackground = LightLavender,
    onSurface = LightLavender
)

// We define a light scheme too, but we'll default to dark as requested
private val LightColorScheme = lightColorScheme(
    primary = DeepViolet,
    secondary = ElectricCyan,
    tertiary = NeonGreen,
    background = Abyss,
    surface = DeepSpace,
    onPrimary = White,
    onBackground = LightLavender,
    onSurface = LightLavender
)

@Composable
fun MaktabaTheme(
    darkTheme: Boolean = true, // Default to true as requested
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled to ensure our palette is used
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

    val view = LocalView.current
    if (!view.isInEditMode) {
        val window = (view.context as Activity).window
        window.statusBarColor = DarkViolet.toArgb()
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
