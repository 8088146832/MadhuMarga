package com.example.madhumarga.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Honey-inspired color palette
val HoneyAmber = Color(0xFFF59E0B)
val HoneyAmberDark = Color(0xFFD97706)
val HoneyAmberLight = Color(0xFFFDE68A)
val BeeBlack = Color(0xFF1C1917)
val HiveBackground = Color(0xFFFFFBEB)
val HiveSurface = Color(0xFFFEF3C7)
val SuccessGreen = Color(0xFF16A34A)
val WarningOrange = Color(0xFFEA580C)
val ErrorRed = Color(0xFFDC2626)

private val LightColorScheme = lightColorScheme(
    primary = HoneyAmber,
    onPrimary = BeeBlack,
    primaryContainer = HoneyAmberLight,
    onPrimaryContainer = BeeBlack,
    secondary = HoneyAmberDark,
    onSecondary = Color.White,
    background = HiveBackground,
    onBackground = BeeBlack,
    surface = HiveSurface,
    onSurface = BeeBlack,
    error = ErrorRed,
    onError = Color.White
)

@Composable
fun MadhuMargaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
