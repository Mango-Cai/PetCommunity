// network/models/response/UserProfileResponse.kt
package com.example.petcommunity.network.models.response

data class UserProfileResponse(
    val id: String,
    val username: String,
    val email: String,
    val nickname: String,
    val avatar: String?,
    val bio: String?,
    val postCount: Int,
    val followingCount: Int,
    val followersCount: Int
)