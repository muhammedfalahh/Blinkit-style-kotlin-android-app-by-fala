package com.oceanx.groceryapp.data.repository

import androidx.lifecycle.LiveData
import com.oceanx.groceryapp.data.local.CartDao
import com.oceanx.groceryapp.data.model.CartItem

class CartRepository(private val cartDao: CartDao) {

    val allCartItems: LiveData<List<CartItem>> = cartDao.getAllCartItems()
    val cartTotal: LiveData<Double?> = cartDao.getCartTotal()
    val cartItemCount: LiveData<Int?> = cartDao.getCartItemCount()

    suspend fun addOrUpdateItem(item: CartItem) {
        val existingItem = cartDao.getCartItem(item.productId)
        if (existingItem != null) {
            existingItem.quantity = item.quantity
            cartDao.updateCartItem(existingItem)
        } else {
            cartDao.insertCartItem(item)
        }
    }

    suspend fun updateQuantity(productId: Int, quantity: Int) {
        val item = cartDao.getCartItem(productId)
        if (item != null) {
            if (quantity <= 0) {
                cartDao.deleteCartItem(item)
            } else {
                item.quantity = quantity
                cartDao.updateCartItem(item)
            }
        }
    }

    suspend fun removeItem(productId: Int) {
        val item = cartDao.getCartItem(productId)
        if (item != null) {
            cartDao.deleteCartItem(item)
        }
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }

    suspend fun getAllItemsSync(): List<CartItem> {
        return cartDao.getAllCartItemsSync()
    }

    suspend fun getCartItem(productId: Int): CartItem? {
        return cartDao.getCartItem(productId)
    }
}
