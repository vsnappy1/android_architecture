package com.randos.data.manager

import android.app.Application
import android.content.IntentFilter
import android.provider.Telephony
import android.util.Log
import com.randos.data.receiver.SmsBroadcastReceiver
import com.randos.domain.manager.OtpReceiver
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject

internal class OtpReceiverImpl @Inject constructor(
    private val application: Application,
    private val smsBroadcastReceiver: SmsBroadcastReceiver
) : OtpReceiver {

    companion object {
        private const val TAG = "OtpReceiverImpl"
    }

    override suspend fun listenForOtp() = suspendCancellableCoroutine { continuation ->

        smsBroadcastReceiver.setOnMessageReceivedListener { message ->
            if (message != null && isValidOtp(message) && continuation.isActive) {
                Log.i(TAG, "Valid OTP received")
                continuation.resume(message) { cause, _, _ -> }
                unregisterOtpReceiver()
            }
        }

        val intentFilter = IntentFilter(Telephony.Sms.Intents.SMS_RECEIVED_ACTION)
        application.registerReceiver(smsBroadcastReceiver, intentFilter)
        continuation.invokeOnCancellation { unregisterOtpReceiver() }
    }

    private fun unregisterOtpReceiver() {
        runCatching {
            application.unregisterReceiver(smsBroadcastReceiver)
            Log.i(TAG, "OTP BroadcastReceiver unregistered")
        }
    }

    private fun isValidOtp(message: String): Boolean =
        message.length == 6 && message.all { it.isDigit() }
}