package com.oceanx.groceryapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oceanx.groceryapp.data.model.CartItem
import com.oceanx.groceryapp.data.model.Order
import com.oceanx.groceryapp.data.repository.CartRepository
import com.oceanx.groceryapp.utils.Constants
import com.oceanx.groceryapp.utils.generateOrderId
import kotlinx.coroutines.launch

class CheckoutViewModel(
    private val cartRepository: CartRepository
) : ViewModel() {

    val cartItems: LiveData<List<CartItem>> = cartRepository.allCartItems
    val cartTotal: LiveData<Double?> = cartRepository.cartTotal

    private val _address = MutableLiveData(Constants.DEFAULT_ADDRESS)
    val address: LiveData<String> = _address

    private val _selectedPayment = MutableLiveData("Cash on Delivery")
    val selectedPayment: LiveData<String> = _selectedPayment

    private val _order = MutableLiveData<Order?>()
    val order: LiveData<Order?> = _order

    private val _addressError = MutableLiveData<String?>()
    val addressError: LiveData<String?> = _addressError

    fun setAddress(address: String) {
        _address.value = address
        if (address.isNotBlank()) {
            _addressError.value = null
        }
    }

    fun setPaymentMethod(method: String) {
        _selectedPayment.value = method
    }

    fun placeOrder() {
        val addr = _address.value
        if (addr.isNullOrBlank()) {
            _addressError.value = "Please enter a delivery address"
            return
        }

        viewModelScope.launch {
            val items = cartRepository.getAllItemsSync()
            val total = items.sumOf { it.price * it.quantity }
            val deliveryFee = if (total >= Constants.FREE_DELIVERY_THRESHOLD) 0.0 else Constants.DELIVERY_FEE

            val order = Order(
                orderId = generateOrderId(),
                items = items,
                total = total + deliveryFee,
                deliveryAddress = addr,
                paymentMethod = _selectedPayment.value ?: "Cash on Delivery",
                estimatedDelivery = "10-15 minutes"
            )

            // Clear cart after placing order
            cartRepository.clearCart()

            _order.value = order
        }
    }

    fun resetOrder() {
        _order.value = null
    }
}
