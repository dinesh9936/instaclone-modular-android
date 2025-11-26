package com.ramasofts.feature_feed.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ramasofts.core_ui.components.InstaImage
import com.ramasofts.feature_feed.model.Post

@Composable
fun FeedPostCard(post: Post) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        // Top bar: username + profile image
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            InstaImage(
                url = post.profileImage,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = post.username)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Post image
        InstaImage(
            url = post.imageUrl,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = post.caption)
    }
}