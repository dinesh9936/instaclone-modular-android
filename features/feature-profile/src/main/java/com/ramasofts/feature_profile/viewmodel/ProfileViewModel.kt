package com.ramasofts.feature_profile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ramasofts.feature_profile.data.ProfileDataResult
import com.ramasofts.feature_profile.data.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileState(
    val loading: Boolean = false,
    val data: ProfileDataResult? = null,
    val error: String? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repo: ProfileRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state

    init {
        loadProfile("ramasofts") // you can pass actual logged user
    }

    fun loadProfile(username: String) {
        viewModelScope.launch {
            _state.value = ProfileState(loading = true)

            try {
                val result = repo.fetchProfile(username)
                _state.value = ProfileState(data = result)
            } catch (e: Exception) {
                _state.value = ProfileState(error = e.message)
            }
        }
    }
}
