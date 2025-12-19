// network/models/response/ApiResponse.kt
package com.example.petcommunity.network.models.response

data class ApiResponse<T>(
    val code: Int,
    val message: String,
    val data: T? = null
)