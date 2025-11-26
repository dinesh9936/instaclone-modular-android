package com.ramasofts.feature_feed.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.ramasofts.core_ui.components.ErrorScreen
import com.ramasofts.core_ui.components.InstaImage
import com.ramasofts.core_ui.components.InstaTopBar
import com.ramasofts.core_ui.components.LoadingScreen
import com.ramasofts.core_ui.theme.InstaTheme
import com.ramasofts.feature_feed.model.Post
import com.ramasofts.feature_feed.viewmodel.FeedState
import com.ramasofts.feature_feed.viewmodel.FeedViewModel

@Composable
fun FeedScreen(viewModel: FeedViewModel) {
    val state by viewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        InstaTopBar(title = "Instagram")

        when {
            state.loading -> LoadingScreen()
            state.error != null -> ErrorScreen(state.error!!)
            else -> FeedList(state.posts)
        }
    }
}


@Composable
fun FeedList(posts: List<Post>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            StoriesRow()
        }

        items(posts) { post ->
            FeedPostCard(post)
        }
    }
}

@Composable
fun StoriesRow() {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(10) { index ->
            StoryItem(
                imageUrl = "https://picsum.photos/200?random=$index",
                username = "user$index"
            )
        }
    }
}

@Composable
fun StoryItem(imageUrl: String, username: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    brush = Brush.linearGradient(
                        listOf(Color.Magenta, Color.Red, Color.Yellow)
                    ),
                    shape = CircleShape
                )
                .padding(4.dp)
        ) {
            Image(
                painter = rememberAsyncImagePainter(imageUrl),
                contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = username,
            fontSize = 12.sp,
            maxLines = 1
        )
    }
}


