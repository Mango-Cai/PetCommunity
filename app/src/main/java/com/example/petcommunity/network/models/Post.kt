// network/models/Post.kt
package com.example.petcommunity.network.models

data class Post(
    val id: String,
    val userId: String,
    val username: String,
    val userAvatar: String?,
    val content: String,
    val images: List<String>,
    val likes: Int,
    val comments: Int,
    val time: String,
    val liked: Boolean
)