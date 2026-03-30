package com.example.ifu.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = ElectricPurple,
    secondary = AuroraBlue,
    tertiary = SunsetPink,
    background = SoftLilac,
    surface = FrostWhite,
    onPrimary = FrostWhite,
    onSecondary = DarkText,
    onBackground = DarkText,
    onSurface = DarkText,
    error = ErrorRed
)

private val DarkColors = darkColorScheme(
    primary = AuroraBlue,
    secondary = SunsetPink,
    tertiary = ElectricPurple,
    background = MidnightBlue,
    surface = DeepIndigo,
    onPrimary = MidnightBlue,
    onSecondary = FrostWhite,
    onBackground = FrostWhite,
    onSurface = FrostWhite,
    error = ErrorRed
)

@Composable
fun IFUTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography(),
        content = content
    )
}

