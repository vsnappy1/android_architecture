package com.randos.domain.manager

import com.randos.domain.model.Location
import kotlinx.coroutines.flow.Flow

interface LocationTracker {

    /**
     * Provides a cold Flow of [Location] updates.
     *
     * Location tracking starts when this Flow is collected and
     * automatically stops when the collector is cancelled.
     *
     * @return A cold [Flow] emitting [Location] updates.
     *
     * @throws SecurityException if location permissions are missing
     *         or not granted.
     */
    fun locationUpdates(): Flow<Location>
}