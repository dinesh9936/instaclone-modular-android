package com.ramasofts.feature_auth.navigation


import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.ramasofts.feature_auth.ui.LoginScreen
import com.ramasofts.feature_auth.viewmodel.AuthViewModel

const val AUTH_ROUTE = "auth_route"

fun NavGraphBuilder.authGraph(
    navController: NavController,
    onSuccess: () -> Unit
) {
    composable(AUTH_ROUTE) {
        val viewModel: AuthViewModel = hiltViewModel()
        LoginScreen(viewModel = viewModel, onLoginSuccess = onSuccess)
    }
}