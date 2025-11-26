package com.ramasofts.feature_feed.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.ramasofts.feature_feed.ui.FeedScreen
import com.ramasofts.feature_feed.viewmodel.FeedViewModel
import androidx.hilt.navigation.compose.hiltViewModel

const val FEED_ROUTE = "feed_route"

fun NavGraphBuilder.feedGraph() {
    composable(FEED_ROUTE) {
        val vm: FeedViewModel = hiltViewModel()
        FeedScreen(viewModel = vm)
    }
}