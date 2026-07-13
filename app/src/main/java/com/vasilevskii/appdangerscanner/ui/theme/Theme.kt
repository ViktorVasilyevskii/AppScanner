package com.vasilevskii.appdangerscanner.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppTypography

private val DarkColorScheme = darkColorScheme(
    background = Color(0xFF0B0E11),
    surfaceVariant = Color(0xFF151A1F),
    surface = Color(0xFF151A1F),
    onBackground = Color(0xFFE6EAF0),
    onSurfaceVariant = Color(0xFFE6EAF0),
    surfaceContainerLow = Color(0xFF888888),
    outline = Color(0xFF424242),
)

@Composable
fun AppDangerScannerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = AppTypography,
        content = content
    )
}