package com.example.petcommunity.network

import com.example.petcommunity.network.models.*
import com.example.petcommunity.network.models.request.*
import com.example.petcommunity.network.models.response.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // 认证相关
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<UserResponse>>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<UserResponse>>

    // 社区相关
    @GET("community/posts")
    suspend fun getPosts(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<ApiResponse<List<Post>>>

    @POST("community/posts")
    suspend fun createPost(@Body request: CreatePostRequest): Response<ApiResponse<Post>>

    @POST("community/posts/{postId}/like")
    suspend fun likePost(@Path("postId") postId: String): Response<ApiResponse<Unit>>

    // 商城相关
    @GET("shop/products")
    suspend fun getProducts(
        @Query("category") category: String? = null,
        @Query("page") page: Int = 1
    ): Response<ApiResponse<List<Product>>>

    @GET("shop/cart")
    suspend fun getCart(): Response<ApiResponse<List<CartItem>>>

    // 个人中心相关
    @GET("profile/user")
    suspend fun getUserProfile(): Response<ApiResponse<UserProfileResponse>>

    @PUT("profile/user")
    suspend fun updateProfile(@Body request: UpdateProfileRequest): Response<ApiResponse<UserProfileResponse>>
}