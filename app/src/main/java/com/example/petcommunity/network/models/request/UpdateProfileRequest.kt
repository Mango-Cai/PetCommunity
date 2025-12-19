// network/models/request/UpdateProfileRequest.kt
package com.example.petcommunity.network.models.request

data class UpdateProfileRequest(
    val nickname: String? = null,
    val avatar: String? = null,
    val bio: String? = null
)