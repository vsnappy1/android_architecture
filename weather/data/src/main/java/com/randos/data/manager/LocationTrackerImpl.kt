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
    override fun locationUpdates(): Flow<Location> = callbackFlow {

        if (!permissionManager.isLocationPermissionGranted()) {
            Log.w(TAG, "Location permission not granted.")
            close(SecurityException("Location permission not granted"))
            return@callbackFlow
        }

        val listener = LocationListener { androidLocation ->
            val location = Location(
                latitude = androidLocation.latitude,
                longitude = androidLocation.longitude,
                accuracy = androidLocation.accuracy,
                altitude = androidLocation.altitude,
                bearing = androidLocation.bearing,
                speed = androidLocation.speed,
                time = androidLocation.time
            )
            Log.i(TAG, "Location update: $location")
            trySend(location)
        }

        val provider = getBestProvider(locationManager)
            ?: run {
                Log.w(TAG, "No available location provider.")
                close(IllegalStateException("No location provider available"))
                return@callbackFlow
            }

        locationManager.requestLocationUpdates(
            provider,
            5_000L,
            0.1f,
            listener
        )

        awaitClose {
            locationManager.removeUpdates(listener)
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