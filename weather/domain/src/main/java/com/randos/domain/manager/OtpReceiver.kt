package com.randos.domain.manager

interface OtpReceiver {
    /**
     * Suspends until a valid 6-digit OTP is received via SMS.
     *
     * - Automatically registers the underlying BroadcastReceiver
     * - Automatically unregisters on success or cancellation
     *
     * @return The 6-digit OTP as a [String]
     */
    suspend fun listenForOtp(): String
}