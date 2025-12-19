// network/models/CartItem.kt
package com.example.petcommunity.network.models

data class CartItem(
    val id: String,
    val productId: String,
    val productName: String,
    val productImage: String,
    val price: Double,
    val quantity: Int,
    val selected: Boolean
)