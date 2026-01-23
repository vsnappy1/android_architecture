package com.randos.domain.manager

import com.randos.domain.model.Location
import kotlinx.coroutines.flow.Flow

interface LocationTracker {
    /**
     * Provides a cold Flow of [Location] updates.
     *
     * The tracker will start monitoring the device's location as soon as this Flow is collected
     * and will automatically stop when the collector cancels its collection.
     *
     * @return A [Flow] that emits [Location] objects. This flow will be empty if location
     *         permissions have not been granted by the user.
     * @throws SecurityException if the necessary location permissions are not declared in the Manifest or granted.
     */
    fun locationUpdates(): Flow<Location>
}