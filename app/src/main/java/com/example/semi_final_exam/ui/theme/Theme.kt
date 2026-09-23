package com.example.semi_final_exam.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MenDarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    secondary = DeepCyan,
    tertiary = SlateGray,
    background = DarkCharcoal,
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    error = Color(0xFFFF5252)
)

private val MenLightColorScheme = lightColorScheme(
    primary = NavyBlue,
    secondary = SteelBlue,
    tertiary = SlateGray,
    background = Color(0xFFF5F7FA),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
    error = Color(0xFFD32F2F)
)

@Composable
fun SemifinalexamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set to false to enforce our custom Men's theme
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) MenDarkColorScheme else MenLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
