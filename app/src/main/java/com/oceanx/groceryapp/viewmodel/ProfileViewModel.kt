package com.oceanx.groceryapp.viewmodel

import androidx.lifecycle.*
import com.oceanx.groceryapp.data.local.ProductDataSource
import com.oceanx.groceryapp.data.model.PastOrder
import com.oceanx.groceryapp.data.model.UserProfile

class ProfileViewModel : ViewModel() {

    private val _userProfile = MutableLiveData<UserProfile>()
    val userProfile: LiveData<UserProfile> = _userProfile

    private val _pastOrders = MutableLiveData<List<PastOrder>>()
    val pastOrders: LiveData<List<PastOrder>> = _pastOrders

    private val _isDarkMode = MutableLiveData(false)
    val isDarkMode: LiveData<Boolean> = _isDarkMode

    private val _isLoggedOut = MutableLiveData(false)
    val isLoggedOut: LiveData<Boolean> = _isLoggedOut

    init {
        loadProfile()
    }

    private fun loadProfile() {
        _userProfile.value = ProductDataSource.getUserProfile()
        _pastOrders.value = ProductDataSource.getPastOrders()
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !(_isDarkMode.value ?: false)
    }

    fun logout() {
        _isLoggedOut.value = true
    }

    fun resetLogout() {
        _isLoggedOut.value = false
    }
}
