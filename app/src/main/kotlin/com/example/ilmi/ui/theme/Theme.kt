package com.example.ilmi.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1C1917),
    secondary = Color(0xFFC5A059),
    tertiary = Color(0xFFD4AF37),
    background = Color(0xFFF9F8F4),
    surface = Color(0xFFF9F8F4),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1917),
    onSurface = Color(0xFF1C1917),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFF5F5F4),
    secondary = Color(0xFFC5A059),
    tertiary = Color(0xFFD4AF37),
    background = Color(0xFF0C0C0C),
    surface = Color(0xFF0C0C0C),
    onPrimary = Color(0xFF1C1917),
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFFF5F5F4),
    onSurface = Color(0xFFF5F5F4),
)

@Composable
fun IlmiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
