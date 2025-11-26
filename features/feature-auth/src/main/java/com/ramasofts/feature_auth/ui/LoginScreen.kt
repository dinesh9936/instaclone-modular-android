package com.ramasofts.feature_auth.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ramasofts.core_ui.components.InstaButton
import com.ramasofts.core_ui.components.InstaTextField
import com.ramasofts.core_ui.components.LoadingScreen
import com.ramasofts.feature_auth.viewmodel.AuthState
import com.ramasofts.feature_auth.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onLoginSuccess: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    when (state) {
        is AuthState.Loading -> LoadingScreen()
        is AuthState.Success -> onLoginSuccess()
        else -> {}
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Login", modifier = Modifier.padding(bottom = 16.dp))

        InstaTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = "Email",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        InstaTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = "Password",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        InstaButton(
            textButton = "Login",
            modifier = Modifier.fillMaxWidth(),
            onClick = { viewModel.login(email, password) }
        )
    }
}
