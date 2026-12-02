package com.azam.aiemailgenerator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppDarkColorScheme = darkColorScheme(
    primary = PrimaryPurple,
    onPrimary = Color.White,
    primaryContainer = SurfaceElevated,
    onPrimaryContainer = TextPrimary,

    secondary = MagentaPink,
    onSecondary = Color.White,
    secondaryContainer = SurfaceElevated,
    onSecondaryContainer = TextPrimary,

    tertiary = BrightPurple,
    onTertiary = Color.White,

    background = BackgroundNavy,
    onBackground = TextPrimary,

    surface = SurfaceNavy,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,

    outline = BorderSubtle,

    error = ErrorRed,
    onError = OnErrorRed
)

@Composable
fun AIEmailGeneratorTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppDarkColorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}