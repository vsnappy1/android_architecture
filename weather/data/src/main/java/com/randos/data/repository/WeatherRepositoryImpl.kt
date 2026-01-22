package com.randos.data.repository

import android.util.Log
import com.randos.data.mapper.WeatherInfoMapper
import com.randos.data.network.WeatherService
import com.randos.domain.model.WeatherInfo
import com.randos.domain.repository.WeatherRepository
import com.randos.domain.type.NetworkResponse
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class WeatherRepositoryImpl @Inject constructor(
    private val weatherService: WeatherService,
    private val dispatcher: CoroutineDispatcher
) : WeatherRepository {
    companion object {
        private const val TAG = "WeatherRepositoryImpl"
    }

    override suspend fun getWeatherData(
        lat: Double,
        long: Double,
        forecastDays: Int
    ): NetworkResponse<List<WeatherInfo>> = withContext(dispatcher) {
        try {
            val result = weatherService.getWeatherInfo(
                latitude = lat,
                longitude = long,
                forecastDays = forecastDays
            )
            NetworkResponse.Success(WeatherInfoMapper.mapToDomain(result))
        } catch (e: Exception) {
            Log.e(TAG, "Failed to get weather data: ${e.message}", e)
            NetworkResponse.Error(e.message ?: "Unknown error")
        }
    }
}