// network/models/request/CreatePostRequest.kt
package com.example.petcommunity.network.models.request

data class CreatePostRequest(
    val content: String,
    val images: List<String>? = null
)