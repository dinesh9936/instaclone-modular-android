package com.ramasofts.core_ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ramasofts.core_ui.theme.InstaTheme

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewInstaButton() {
    InstaTheme {
        InstaButton(textButton = "Login") {}
    }
}