package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PengoColorScheme = darkColorScheme(
    primary = PengoGreen,
    onPrimary = PengoBg,
    secondary = PengoBlue,
    onSecondary = PengoBg,
    tertiary = PengoQuestPurple,
    background = PengoBg,
    onBackground = PengoTextPrimary,
    surface = PengoSurface,
    onSurface = PengoTextPrimary,
    surfaceVariant = PengoSurfaceElevated,
    onSurfaceVariant = PengoTextSecondary,
    outline = PengoBorder,
    error = PengoRed,
    onError = PengoTextPrimary
)

@Composable
fun PengoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PengoColorScheme,
        typography = PengoTypography,
        content = content
    )
}
