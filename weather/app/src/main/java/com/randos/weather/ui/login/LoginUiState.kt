package com.randos.weather.ui.login

data class LoginUiState(
    val isMessageReadPermissionGranted: Boolean = false,
    val isLoading: Boolean = false,
    val otp: String = "",
    val isOtpSent: Boolean = false,
    val isOtpVerified: Boolean = false,
)