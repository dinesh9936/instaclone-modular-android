package com.ramasofts.feature_feed.model

data class Post(
    val id: Int,
    val albumId: Int,
    val title: String,
    val url: String,
    val thumbnailUrl: String,
)