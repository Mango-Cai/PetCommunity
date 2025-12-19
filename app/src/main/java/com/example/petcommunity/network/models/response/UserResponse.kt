// network/models/response/UserResponse.kt
package com.example.petcommunity.network.models.response

data class UserResponse(
    val id: String,
    val username: String,
    val email: String,
    val nickname: String,
    val avatar: String?,
    val token: String
)