package com.oceanx.groceryapp.data.model

data class UserProfile(
    val name: String,
    val email: String,
    val phone: String,
    val imageUrl: String,
    val addresses: List<SavedAddress>,
    val memberSince: String
)

data class SavedAddress(
    val label: String,
    val address: String,
    val icon: Int
)

data class PastOrder(
    val orderId: String,
    val date: String,
    val total: Double,
    val itemCount: Int,
    val status: String,
    val items: List<PastOrderItem>
)

data class PastOrderItem(
    val name: String,
    val imageUrl: String
)
