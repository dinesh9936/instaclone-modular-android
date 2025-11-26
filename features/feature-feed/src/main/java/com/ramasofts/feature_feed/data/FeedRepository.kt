package com.ramasofts.feature_feed.data

import android.util.Log
import com.ramasofts.core_database.dao.PostDao
import com.ramasofts.core_database.mapper.toEntity
import com.ramasofts.core_network.api.ApiService
import com.ramasofts.core_network.util.ApiResult
import com.ramasofts.feature_feed.model.Post
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FeedRepository @Inject constructor(
    private val api: ApiService,
    private val dao: PostDao
) {

    fun getLocalFeed(): Flow<List<Post>> {
        return dao.getAllPosts().map { entities ->
            entities.map { e ->
                Post(
                    id = e.id,
                    title = e.title,
                    url = e.url,
                    albumId = e.albumId,
                    thumbnailUrl = e.thumbnailUrl
                )
            }
        }
    }

    suspend fun refreshFeed(): ApiResult<Unit> {
        return try {
            val response = api.getPosts()
            dao.clearPosts()
            dao.insertPosts(response.map { it.toEntity() })
            ApiResult.Success(Unit)
        } catch (e: Exception) {
            Log.d("TAG", "refreshFeed: $e")
            ApiResult.Error(e.message ?: "Unknown Error")
        }
    }
}