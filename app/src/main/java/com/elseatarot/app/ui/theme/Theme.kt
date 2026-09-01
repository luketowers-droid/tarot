package com.elseatarot.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = MysticEmber,
    onPrimary = Color(0xFF1A0E05),
    primaryContainer = MysticBrown,
    onPrimaryContainer = MysticParchment,
    secondary = MysticGold,
    onSecondary = Color(0xFF1A0E05),
    secondaryContainer = MysticBrownLight,
    onSecondaryContainer = MysticParchment,
    tertiary = CelestialAmber,
    background = ObsidianBlack,
    onBackground = MysticParchment,
    surface = DeepVelvetBrown,
    onSurface = MysticParchment,
    surfaceVariant = MysticBrown,
    onSurfaceVariant = MysticParchmentMuted,
    outline = MysticBorderBrown,
    outlineVariant = MysticBorderAccent,
    error = WrongGlowCrimson,
    onError = Color.White
)

@Composable
fun ElseaTarotTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = TarotTypography,
        content = content
    )
}
