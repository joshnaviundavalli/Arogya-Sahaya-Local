package com.example.arogyasahaya.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = HighContrastPrimary,
    secondary = HighContrastSecondary,
    tertiary = GreenSuccess,
    background = HighContrastBackground,
    surface = HighContrastSurface,
    onPrimary = HighContrastBackground,
    onSecondary = HighContrastBackground,
    onTertiary = HighContrastBackground,
    onBackground = HighContrastText,
    onSurface = HighContrastText,
)

@Composable
fun ArogyaSahayaTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme // Force high-contrast light theme for clarity
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
