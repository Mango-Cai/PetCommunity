// network/models/request/RegisterRequest.kt
package com.example.petcommunity.network.models.request

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)