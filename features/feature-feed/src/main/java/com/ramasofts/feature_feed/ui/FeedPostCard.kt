package com.ramasofts.feature_feed.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import coil.compose.rememberAsyncImagePainter
import com.ramasofts.core_ui.components.InstaImage
import com.ramasofts.feature_feed.model.Post

@Composable
fun FeedPostCard(post: Post) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
    ) {

        // Header Row: Profile + username + menu
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(post.thumbnailUrl),
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(text = post.title, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.weight(1f))

            Icon(imageVector = Icons.Default.MoreVert, contentDescription = null)
        }

        // Post Image
        Image(
            painter = rememberAsyncImagePainter(post.thumbnailUrl),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp),
            contentScale = ContentScale.Crop
        )

        // Actions Row (Like, Comment, Share, Save)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) { Icon(Icons.Default.FavoriteBorder, contentDescription = "Like") }
            IconButton(onClick = {}) { Icon(Icons.Default.ChatBubbleOutline, contentDescription = "Comment") }
            IconButton(onClick = {}) { Icon(Icons.Default.Send, contentDescription = "Share") }

            Spacer(modifier = Modifier.weight(1f))

            IconButton(onClick = {}) { Icon(Icons.Default.BookmarkBorder, contentDescription = "Save") }
        }

        // Likes count
        Text(
            text = "${(50..500).random()} likes",
            modifier = Modifier.padding(horizontal = 12.dp),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Caption section
        Text(
            text = buildAnnotatedString {
                append(post.title)
                append(" ")
                append(post.id.toString())
            },
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}

