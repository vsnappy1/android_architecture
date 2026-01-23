package com.randos.data.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony

internal class SmsBroadcastReceiver : BroadcastReceiver() {

    private var onSmsReceived: (String?) -> Unit = {}

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            messages.forEach { sms ->
                onSmsReceived(sms.messageBody)
            }
        }
    }

    fun setOnMessageReceivedListener(listener: (String?) -> Unit) {
        onSmsReceived = listener
    }
}