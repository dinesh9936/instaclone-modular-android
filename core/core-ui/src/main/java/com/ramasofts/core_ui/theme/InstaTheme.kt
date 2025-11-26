package com.ramasofts.core_ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color

@Composable
fun InstaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            primary = InstaBlue,
            onPrimary = Color.White,
            background = InstaWhite,
            surface = InstaWhite
        ),
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}