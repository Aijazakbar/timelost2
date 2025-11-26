package com.example.timelost2.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkBlue = Color(0xFF0D47A1)
private val DarkBlueVariant = Color(0xFF1565C0)
private val OnDarkBlue = Color(0xFFFFFFFF)

private val DarkColorScheme = darkColorScheme(
    primary = DarkBlue,
    onPrimary = OnDarkBlue,
    secondary = DarkBlueVariant,
    onSecondary = OnDarkBlue,
    background = DarkBlueVariant,
    onBackground = OnDarkBlue,
    surface = DarkBlue,
    onSurface = OnDarkBlue,
)

@Composable
fun TimeLost2Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography(),
        content = content
    )
}
