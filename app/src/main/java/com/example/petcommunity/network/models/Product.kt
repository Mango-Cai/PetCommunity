// network/models/Product.kt
package com.example.petcommunity.network.models

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double?,
    val imageUrl: String,
    val category: String,
    val rating: Double,
    val reviewCount: Int,
    val stock: Int
)