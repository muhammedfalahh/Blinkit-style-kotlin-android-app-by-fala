package com.oceanx.groceryapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oceanx.groceryapp.data.model.CartItem
import com.oceanx.groceryapp.data.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel(
    private val cartRepository: CartRepository
) : ViewModel() {

    val cartItems: LiveData<List<CartItem>> = cartRepository.allCartItems
    val cartTotal: LiveData<Double?> = cartRepository.cartTotal
    val cartItemCount: LiveData<Int?> = cartRepository.cartItemCount

    fun updateQuantity(productId: Int, quantity: Int) {
        viewModelScope.launch {
            cartRepository.updateQuantity(productId, quantity)
        }
    }

    fun removeItem(productId: Int) {
        viewModelScope.launch {
            cartRepository.removeItem(productId)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }

    fun getDeliveryFee(subtotal: Double): Double {
        return if (subtotal >= com.oceanx.groceryapp.utils.Constants.FREE_DELIVERY_THRESHOLD) {
            0.0
        } else {
            com.oceanx.groceryapp.utils.Constants.DELIVERY_FEE
        }
    }

    fun getTotal(subtotal: Double): Double {
        return subtotal + getDeliveryFee(subtotal)
    }
}
