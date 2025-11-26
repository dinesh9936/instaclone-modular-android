package com.ramasofts.feature_feed.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ramasofts.core_ui.components.ErrorScreen
import com.ramasofts.core_ui.components.InstaImage
import com.ramasofts.core_ui.components.InstaTopBar
import com.ramasofts.core_ui.components.LoadingScreen
import com.ramasofts.feature_feed.model.Post
import com.ramasofts.feature_feed.viewmodel.FeedState
import com.ramasofts.feature_feed.viewmodel.FeedViewModel

@Composable
fun FeedScreen(
    viewModel: FeedViewModel
) {
    val state by viewModel.state.collectAsState()

    Column {
        InstaTopBar(title = "InstaClone")

        when {
            state.loading -> LoadingScreen()
            state.error != null -> ErrorScreen(state.error ?: "Error")
            else -> FeedList(posts = state.posts)
        }
    }
}

@Composable
fun FeedList(posts: List<Post>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(posts) { post ->
            FeedPostCard(post = post)
        }
    }
}