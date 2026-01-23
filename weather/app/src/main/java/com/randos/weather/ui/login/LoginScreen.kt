package com.randos.weather.ui.login

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val state by viewModel.state.observeAsState(LoginUiState())
    LoginScreen(
        modifier = modifier,
        state = state,
        onSendOtp = viewModel::sendOtp,
        onVerifyOtp = viewModel::verifyOtp,
        onOtpChange = viewModel::onOtpChange,
        onPermissionChange = viewModel::updatePermissionState
    )
}

@Composable
private fun LoginScreen(
    modifier: Modifier = Modifier,
    state: LoginUiState,
    onSendOtp: () -> Unit = {},
    onVerifyOtp: () -> Unit = {},
    onOtpChange: (String) -> Unit = {},
    onPermissionChange: () -> Unit = {}
) {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        if (it) {
            onPermissionChange()
        }
    }
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (!state.isMessageReadPermissionGranted) {
            Button(onClick = {
                launcher.launch(Manifest.permission.RECEIVE_SMS)
            }) {
                Text(text = "Grant Sms Permission")
            }
            LaunchedEffect(Unit) {
                launcher.launch(Manifest.permission.RECEIVE_SMS)
            }
            return@Column
        }

        if (state.isOtpVerified) {
            Text(text = "OTP verified")
            Icon(
                modifier = Modifier.size(64.dp),
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = Color.Green
            )
        }

        if (state.isOtpSent && !state.isOtpVerified) {
            Text(text = "OTP sent to your phone")
            OutlinedTextField(value = state.otp, onValueChange = onOtpChange)
            Button(onClick = onVerifyOtp) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White
                    )
                } else {
                    Text(text = "Verify")
                }
            }
        }

        if (!state.isOtpSent) {
            Button(onClick = onSendOtp) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White
                    )
                } else {
                    Text(text = "Send OTP")
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun LoginScreenPreview() {
    LoginScreen(state = LoginUiState())
}