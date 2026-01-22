package com.randos.domain.repository

import com.randos.domain.model.WeatherInfo
import com.randos.domain.type.NetworkResponse

interface WeatherRepository {
    /**
     * Get weather data for a given location and number of forecast days.
     */
    suspend fun getWeatherData(
        lat: Double,
        long: Double,
        forecastDays: Int = 3
    ): NetworkResponse<List<WeatherInfo>>
}