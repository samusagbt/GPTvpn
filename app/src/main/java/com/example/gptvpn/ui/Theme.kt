package com.example.gptvpn.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF4C7DFF),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFF4B400),
    background = Color(0xFF0A0F1F),
    surface = Color(0xFF111830),
    surfaceVariant = Color(0xFF1E2744),
    onSurface = Color(0xFFE6E8F0),
    outline = Color(0xFF2E3A5C)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF4C7DFF),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFF4B400),
    background = Color(0xFFF6F7FB),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFE8EBF5),
    onSurface = Color(0xFF0B1226),
    outline = Color(0xFFCBD2E6)
)

@Composable
fun GPTVpnTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (useDarkTheme) DarkColors else LightColors,
        typography = MaterialTheme.typography,
        shapes = MaterialTheme.shapes,
        content = content
    )
}
