package com.oceanx.groceryapp.data.model

data class Order(
    val orderId: String,
    val items: List<CartItem>,
    val total: Double,
    val deliveryAddress: String,
    val paymentMethod: String,
    val estimatedDelivery: String = "10-15 minutes"
)
