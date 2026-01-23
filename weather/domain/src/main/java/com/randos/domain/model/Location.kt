package com.randos.domain.model

data class Location (
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val accuracy: Float = 0.0f,
    val altitude: Double = 0.0,
    val bearing: Float = 0.0f,
    val speed: Float = 0.0f,
    val time: Long = 0
)