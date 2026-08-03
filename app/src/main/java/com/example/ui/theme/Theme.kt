package com.example.ui.theme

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
    primary = IvoirienGreen,
    onPrimary = Color.White,
    primaryContainer = IvoirienGreenDark,
    onPrimaryContainer = Color.White,
    secondary = IvoirienOrange,
    onSecondary = Color.White,
    secondaryContainer = IvoirienOrangeDark,
    onSecondaryContainer = Color.White,
    tertiary = IvoirienGold,
    background = DarkBackground,
    onBackground = TextPrimaryDark,
    surface = DarkSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSecondaryDark,
    outline = DarkCardBorder
)

private val LightColorScheme = lightColorScheme(
    primary = IvoirienGreen,
    onPrimary = Color.White,
    primaryContainer = IvoirienGreenLight,
    onPrimaryContainer = IvoirienGreenDark,
    secondary = IvoirienOrange,
    onSecondary = Color.White,
    secondaryContainer = IvoirienOrangeLight,
    onSecondaryContainer = IvoirienOrangeDark,
    tertiary = IvoirienGold,
    background = LightBackground,
    onBackground = TextPrimary,
    surface = LightSurface,
    onSurface = TextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = LightCardBorder
)

@Composable
fun SmartStudyTheme(
    darkTheme: Boolean = false, // Default to luminous clear modern theme (#F8FAF9 light theme)
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    LHeureIvoirienneTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}

@Composable
fun LHeureIvoirienneTheme(
    darkTheme: Boolean = false, // Light theme is primary, dark theme disabled by default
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
        typography = Typography,
        content = content
    )
}

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    LHeureIvoirienneTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}

