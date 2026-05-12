package com.oceanx.groceryapp.data.model

data class PromoBanner(
    val id: Int,
    val title: String,
    val subtitle: String,
    val imageUrl: String,
    val gradientDrawable: Int,
    val actionText: String,
    val category: String
)
