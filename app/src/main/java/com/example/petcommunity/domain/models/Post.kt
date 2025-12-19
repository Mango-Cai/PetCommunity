package com.example.petcommunity.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Post(
    val id: String,
    val username: String,
    val userAvatar: String?,
    val content: String,
    val images: List<String>,
    val likes: Int,
    val comments: Int,
    val time: String,
    val liked: Boolean
) : Parcelable  // 添加 Parcelable 接口