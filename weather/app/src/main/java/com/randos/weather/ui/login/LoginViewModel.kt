package com.randos.weather.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.randos.domain.manager.OtpReceiver
import com.randos.domain.manager.PermissionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val otpReceiver: OtpReceiver,
    private val permissionManager: PermissionManager
) : ViewModel() {

    private val _state = MutableLiveData(LoginUiState())
    val state: LiveData<LoginUiState> = _state

    init {
        _state.value =
            _state.value?.copy(isMessageReadPermissionGranted = permissionManager.isSmsPermissionGranted())
    }

    fun updatePermissionState() {
        _state.value =
            _state.value?.copy(isMessageReadPermissionGranted = permissionManager.isSmsPermissionGranted())
    }

    fun sendOtp() {
        viewModelScope.launch {
            _state.value = _state.value?.copy(isLoading = true)
            // Simulate OTP send
            delay(1000)
            _state.value = _state.value?.copy(isOtpSent = true, isLoading = false)
            val otp = otpReceiver.listenForOtp()
            _state.value = _state.value?.copy(isLoading = true, otp = otp)
            verifyOtp()
        }
    }

    fun verifyOtp() {
        viewModelScope.launch {
            delay(300)
            _state.value = _state.value?.copy(isLoading = true)
            delay(1000)
            _state.value = _state.value?.copy(isOtpVerified = true, isLoading = false)
        }
    }

    fun onOtpChange(otp: String) {
        _state.value = _state.value?.copy(otp = otp)
    }
}