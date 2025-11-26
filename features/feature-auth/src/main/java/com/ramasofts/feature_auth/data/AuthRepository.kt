package com.ramasofts.feature_auth.data

import com.ramasofts.core_network.api.ApiService
import com.ramasofts.core_network.util.ApiResult
import com.ramasofts.core_network.util.safeApiCall
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun login(email: String, password: String): ApiResult<Boolean> {
        return safeApiCall {
            // call API (replace with real endpoint)
            api.getPosts()
            true // mock success for now
        }
    }
}