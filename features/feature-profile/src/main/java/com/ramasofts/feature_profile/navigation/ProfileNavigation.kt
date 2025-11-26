package com.ramasofts.feature_profile.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.ramasofts.feature_profile.ui.ProfileScreen
import com.ramasofts.feature_profile.viewmodel.ProfileViewModel

const val PROFILE_ROUTE = "profile_route"

fun NavGraphBuilder.profileGraph() {
    composable(PROFILE_ROUTE) {
        val vm: ProfileViewModel = hiltViewModel()
        ProfileScreen(viewModel = vm)
    }
}
