package com.oceanx.groceryapp.utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.oceanx.groceryapp.data.repository.CartRepository
import com.oceanx.groceryapp.data.repository.ProductRepository
import com.oceanx.groceryapp.viewmodel.*

class ViewModelFactory(
    private val productRepository: ProductRepository? = null,
    private val cartRepository: CartRepository? = null
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(
                    productRepository ?: throw IllegalArgumentException("ProductRepository required"),
                    cartRepository ?: throw IllegalArgumentException("CartRepository required")
                ) as T
            }
            modelClass.isAssignableFrom(CartViewModel::class.java) -> {
                CartViewModel(
                    cartRepository ?: throw IllegalArgumentException("CartRepository required")
                ) as T
            }
            modelClass.isAssignableFrom(CheckoutViewModel::class.java) -> {
                CheckoutViewModel(
                    cartRepository ?: throw IllegalArgumentException("CartRepository required")
                ) as T
            }
            modelClass.isAssignableFrom(TrackingViewModel::class.java) -> {
                TrackingViewModel() as T
            }
            modelClass.isAssignableFrom(ProfileViewModel::class.java) -> {
                ProfileViewModel() as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
