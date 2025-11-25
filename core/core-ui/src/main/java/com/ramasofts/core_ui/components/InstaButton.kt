package com.ramasofts.core_ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ramasofts.core_ui.theme.InstaBlue
import com.ramasofts.core_ui.theme.InstaWhite


@Composable
fun InstaButton(
    textButton: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = InstaBlue,
            contentColor = InstaWhite
        )
    ) {
        Text(
            text = textButton
        )
    }
}