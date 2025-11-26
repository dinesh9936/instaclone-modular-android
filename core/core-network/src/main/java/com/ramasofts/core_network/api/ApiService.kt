package com.ramasofts.core_network.api

import com.ramasofts.core_network.model.PostNetworkModel
import retrofit2.http.GET

interface ApiService {

    @GET("photos")
    suspend fun getPosts(): List<PostNetworkModel>
}