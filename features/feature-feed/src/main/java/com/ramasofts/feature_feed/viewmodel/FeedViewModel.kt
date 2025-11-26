package com.ramasofts.feature_feed.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ramasofts.core_network.util.ApiResult
import com.ramasofts.feature_feed.data.FeedRepository
import com.ramasofts.feature_feed.model.Post
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FeedState(
    val loading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val repo: FeedRepository
) : ViewModel() {

    private val _state = MutableStateFlow(FeedState())
    val state: StateFlow<FeedState> = _state

    init {
        loadFeed()
    }

    private fun loadFeed() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true)

            // load local DB
            repo.getLocalFeed().collect { posts ->
                _state.value = _state.value.copy(posts = posts)
            }
        }

        viewModelScope.launch {
            when (val result = repo.refreshFeed()) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(loading = false)
                }
                is ApiResult.Error -> {
                    _state.value = _state.value.copy(error = result.message, loading = false)
                }
            }
        }
    }
}