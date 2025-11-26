package com.ramasofts.feature_upload.data

import com.ramasofts.core_network.api.ApiService
import com.ramasofts.core_network.util.ApiResult
import javax.inject.Inject

class UploadRepository @Inject constructor(
    private val api: ApiService
) {

    suspend fun uploadImage(imageBytes: ByteArray, caption: String): ApiResult<Unit> {
        // Replace with real endpoint later
        return ApiResult.Success(Unit)
    }
}