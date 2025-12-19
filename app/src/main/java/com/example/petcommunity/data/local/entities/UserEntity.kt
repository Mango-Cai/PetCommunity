package com.example.petcommunity.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val username: String,
    val email: String,
    val nickname: String?,
    val avatar: String?,
    val token: String,
    val createdAt: Long = System.currentTimeMillis()
)