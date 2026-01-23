package com.randos.domain.manager

interface PermissionManager {
    fun isLocationPermissionGranted(): Boolean
    fun isSmsPermissionGranted(): Boolean
}