package com.ramasofts.feature_profile.model


data class Profile(
    val username: String,
    val profileImage: String,
    val bio: String,
    val posts: List<String> // list of post image URLs
)