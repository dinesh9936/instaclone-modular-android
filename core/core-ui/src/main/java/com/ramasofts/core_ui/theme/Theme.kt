package com.ramasofts.core_ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun InstaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            primary = InstaBlue,
            onPrimary = InstaWhite
        ),
        typography = AppTypography,
        content = content
    )
}