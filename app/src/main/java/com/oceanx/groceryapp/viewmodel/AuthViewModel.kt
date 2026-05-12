package com.oceanx.groceryapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.oceanx.groceryapp.utils.Constants

class AuthViewModel : ViewModel() {

    private val _phoneNumber = MutableLiveData<String>()
    val phoneNumber: LiveData<String> = _phoneNumber

    private val _isPhoneValid = MutableLiveData<Boolean>()
    val isPhoneValid: LiveData<Boolean> = _isPhoneValid

    private val _otpVerified = MutableLiveData<Boolean>()
    val otpVerified: LiveData<Boolean> = _otpVerified

    private val _otpError = MutableLiveData<String?>()
    val otpError: LiveData<String?> = _otpError

    fun setPhoneNumber(phone: String) {
        _phoneNumber.value = phone
        _isPhoneValid.value = phone.length >= 10
    }

    fun verifyOtp(otp: String) {
        if (otp == Constants.FAKE_OTP) {
            _otpVerified.value = true
            _otpError.value = null
        } else {
            _otpVerified.value = false
            _otpError.value = "Invalid OTP. Please try again."
        }
    }

    fun resetOtpState() {
        _otpVerified.value = false
        _otpError.value = null
    }
}
