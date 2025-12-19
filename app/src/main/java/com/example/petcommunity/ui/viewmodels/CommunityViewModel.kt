package com.example.petcommunity.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcommunity.data.repository.PostRepository
import com.example.petcommunity.domain.models.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CommunityViewModel : ViewModel() {
    private val postRepository = PostRepository()  // 直接创建实例

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val result = postRepository.getPosts()
                _posts.value = result
            } catch (e: Exception) {
                _error.value = "加载失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun likePost(postId: String) {
        viewModelScope.launch {
            try {
                postRepository.likePost(postId)
                // 更新本地状态
                val updatedPosts = _posts.value.map { post ->
                    if (post.id == postId) {
                        post.copy(
                            likes = if (post.liked) post.likes - 1 else post.likes + 1,
                            liked = !post.liked
                        )
                    } else {
                        post
                    }
                }
                _posts.value = updatedPosts
            } catch (e: Exception) {
                _error.value = "操作失败"
            }
        }
    }
}