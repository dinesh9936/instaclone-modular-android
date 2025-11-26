package com.ramasofts.feature_upload.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ramasofts.core_network.util.ApiResult
import com.ramasofts.feature_upload.data.UploadRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UploadState {
    object Idle : UploadState()
    object Uploading : UploadState()
    object Success : UploadState()
    data class Error(val message: String) : UploadState()
}

@HiltViewModel
class UploadViewModel @Inject constructor(
    private val repo: UploadRepository
) : ViewModel() {

    private val _state = MutableStateFlow<UploadState>(UploadState.Idle)
    val state: StateFlow<UploadState> = _state

    fun upload(imageBytes: ByteArray, caption: String) {
        viewModelScope.launch {
            _state.value = UploadState.Uploading

            when (val result = repo.uploadImage(imageBytes, caption)) {
                is ApiResult.Success -> _state.value = UploadState.Success
                is ApiResult.Error -> _state.value = UploadState.Error(result.message)
            }
        }
    }
}