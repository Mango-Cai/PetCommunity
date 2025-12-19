package com.example.petcommunity.data.repository

import com.example.petcommunity.domain.models.Post

class PostRepository {
    suspend fun getPosts(): List<Post> {
        return listOf(
            Post(
                id = "1",
                username = "喵星人铲屎官",
                userAvatar = null,
                content = "今天带我家猫咪去做了体检，一切健康！",
                images = listOf(),
                likes = 24,
                comments = 5,
                time = "2小时前",
                liked = false
            ),
            Post(
                id = "2",
                username = "汪星人乐园",
                userAvatar = null,
                content = "分享一张我家狗狗的可爱睡姿～",
                images = listOf(),
                likes = 156,
                comments = 23,
                time = "5小时前",
                liked = true
            ),
            Post(
                id = "3",
                username = "兔兔爱好者",
                userAvatar = null,
                content = "新买的兔子窝，小家伙很喜欢！",
                images = listOf(),
                likes = 89,
                comments = 12,
                time = "1天前",
                liked = false
            )
        )
    }

    suspend fun likePost(postId: String) {
        println("Liked post: $postId")
    }
}