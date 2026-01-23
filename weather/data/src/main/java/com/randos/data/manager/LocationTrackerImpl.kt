package com.randos.data.manager

import android.annotation.SuppressLint
import android.location.LocationListener
import android.location.LocationManager
import android.util.Log
import com.randos.domain.manager.LocationTracker
import com.randos.domain.manager.PermissionManager
import com.randos.domain.model.Location
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

internal class LocationTrackerImpl @Inject constructor(
    private val locationManager: LocationManager,
    private val permissionManager: PermissionManager
) : LocationTracker {

    companion object {
        private const val TAG = "LocationTrackerImpl"
    }

    @SuppressLint("MissingPermission")
    @Throws(SecurityException::class, Exception::class)
    override fun locationUpdates(): Flow<Location> = callbackFlow {
        if (!permissionManager.isLocationPermissionGranted()) {
            close()
            Log.w(TAG, "Location permission is not granted.")
            throw SecurityException("Location permission is not granted.")
        }
        val locationUpdateListener = LocationListener {
            val location = Location(
                it.latitude,
                it.longitude,
                it.accuracy,
                it.altitude,
                it.bearing,
                it.speed,
                it.time
            )
            Log.i(TAG, "Location update: $location")
            trySend(location)
        }

        val provider = getBestProvider(locationManager)

        if (provider == null) {
            close()
            Log.w(TAG, "Location provider is not available.")
            throw Exception("Location provider is not available.")
        }

        locationManager.requestLocationUpdates(
            provider,
            5000L,
            0.1f,
            locationUpdateListener
        )

        awaitClose {
            locationUpdateListener.let { locationManager.removeUpdates(it) }
            Log.i(TAG, "Location updates stopped.")
        }
    }

    private fun getBestProvider(locationManager: LocationManager): String? {
        return when {
            locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
            locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
            locationManager.isProviderEnabled(LocationManager.PASSIVE_PROVIDER) -> LocationManager.PASSIVE_PROVIDER
            else -> null
        }
    }
}