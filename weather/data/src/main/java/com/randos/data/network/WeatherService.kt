package com.randos.data.network

import com.randos.data.model.WeatherInfo
import retrofit2.http.GET
import retrofit2.http.Query

internal interface WeatherService {

    @GET("v1/forecast?daily=sunrise,sunset,rain_sum,showers_sum,snowfall_sum,precipitation_sum,temperature_2m_max,temperature_2m_min&timezone=America%2FNew_York&wind_speed_unit=mph&temperature_unit=fahrenheit")
    suspend fun getWeatherInfo(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("forecast_days") forecastDays: Int
    ): WeatherInfo
}