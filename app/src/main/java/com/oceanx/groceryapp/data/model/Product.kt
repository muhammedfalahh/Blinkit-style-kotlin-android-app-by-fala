package com.oceanx.groceryapp.data.model

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val image: Int,
    val unit: String,
    val description: String = "",
    var quantity: Int = 0,
    val imageUrl: String = "",
    val originalPrice: Double = 0.0,
    val discount: Int = 0
)
