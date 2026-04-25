package com.pawpatrol.learning.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary   = PawBlue,
    secondary = PawYellow,
    tertiary  = PawRed,
    background = SkyTop,
    surface   = SkyBottom,
)

@Composable
fun PawPatrolTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        content = content
    )
}
