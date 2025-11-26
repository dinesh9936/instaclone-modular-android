package com.ramasofts.feature_profile.data

import com.ramasofts.core_network.api.ApiService
import javax.inject.Inject

class ProfileRepository @Inject constructor(
    private val api: ApiService
) {

    suspend fun fetchProfile(username: String): ProfileDataResult {
        // TODO: Replace with real API
        return ProfileDataResult(
            username = username,
            profileImage = "https://picsum.photos/200",
            bio = "Android Developer • Kotlin • Compose",
            posts = List(12) { "https://picsum.photos/400?random=$it" }
        )
    }
}

data class ProfileDataResult(
    val username: String,
    val profileImage: String,
    val bio: String,
    val posts: List<String>
)