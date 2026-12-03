package com.example.chekeate.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val MetroLightColorScheme = lightColorScheme(
    primary = MetroLimeGreen,
    onPrimary = MetroTextDark,
    secondary = MetroMint,
    onSecondary = MetroTextDark,
    tertiary = MetroGrayButton,
    onTertiary = MetroTextDark,
    background = MetroWhite,
    onBackground = MetroTextDark,
    surface = MetroWhite,
    onSurface = MetroTextDark,
    surfaceVariant = MetroHeaderGray,
    onSurfaceVariant = MetroTextDark,
    error = MetroRedDelete,
    onError = MetroWhite,
    outline = MetroBorderGray
)

@Composable
fun ChekeateTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MetroLightColorScheme,
        typography = Typography,
        content = content
    )
}
