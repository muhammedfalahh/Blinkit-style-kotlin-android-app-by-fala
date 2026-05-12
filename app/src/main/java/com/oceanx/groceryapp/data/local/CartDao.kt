package com.oceanx.groceryapp.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.oceanx.groceryapp.data.model.CartItem

@Dao
interface CartDao {

    @Query("SELECT * FROM cart_items ORDER BY name ASC")
    fun getAllCartItems(): LiveData<List<CartItem>>

    @Query("SELECT * FROM cart_items WHERE productId = :productId")
    suspend fun getCartItem(productId: Int): CartItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(item: CartItem)

    @Update
    suspend fun updateCartItem(item: CartItem)

    @Delete
    suspend fun deleteCartItem(item: CartItem)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    @Query("SELECT SUM(price * quantity) FROM cart_items")
    fun getCartTotal(): LiveData<Double?>

    @Query("SELECT SUM(quantity) FROM cart_items")
    fun getCartItemCount(): LiveData<Int?>

    @Query("SELECT * FROM cart_items")
    suspend fun getAllCartItemsSync(): List<CartItem>
}
