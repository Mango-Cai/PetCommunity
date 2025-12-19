package com.example.petcommunity.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val username: String,
    val userAvatar: String?,
    val content: String,
    val images: String, // 用逗号分隔的字符串
    val likes: Int,
    val comments: Int,
    val liked: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)