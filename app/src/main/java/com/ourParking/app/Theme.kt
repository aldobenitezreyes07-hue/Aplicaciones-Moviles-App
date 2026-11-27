package com.example.ourparking
//8.patrón Inyección de dependencias

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ParkingColorScheme = lightColorScheme(
    primary = Color(0xFF1765B8),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDAE8FF),
    onPrimaryContainer = Color(0xFF082D59),
    secondary = Color(0xFFFFA726),
    onSecondary = Color(0xFF241600),
    tertiary = Color(0xFF2E7D32),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF171B24),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF171B24),
    surfaceVariant = Color(0xFFF1F3F8),
    onSurfaceVariant = Color(0xFF606779),
    outline = Color(0xFF777F90),
    outlineVariant = Color(0xFFDDE1EA)
)

@Composable
fun OurParkingTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ParkingColorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}