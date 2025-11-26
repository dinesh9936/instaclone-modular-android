package com.ramasofts.feature_feed.model

data class Post(
    val id: String,
    val username: String,
    val profileImage: String,
    val imageUrl: String,
    val caption: String
)