package com.randos.data.mapper

import android.util.Log
import com.randos.domain.model.WeatherInfo
import java.time.LocalDate
import java.time.LocalDateTime

internal object WeatherInfoMapper {
    private const val TAG = "WeatherInfoMapper"

    fun mapToDomain(weatherInfo: com.randos.data.model.WeatherInfo): List<WeatherInfo> {
        val list = mutableListOf<WeatherInfo>()

        val daily = weatherInfo.daily
        val dailyUnits = weatherInfo.dailyUnits
        try {
            daily.time.mapIndexed { index, time ->
                val weatherInfo = WeatherInfo(
                    date = LocalDate.parse(time),
                    timeZone = weatherInfo.timezone,
                    rain = "${daily.rainSum[index]} ${dailyUnits.rainSum}",
                    showers = "${daily.showersSum[index]} ${dailyUnits.showersSum}",
                    snowfall = "${daily.snowfallSum[index]} ${dailyUnits.snowfallSum}",
                    precipitation = "${daily.precipitationSum[index]} ${dailyUnits.precipitationSum}",
                    temperatureMin = "${daily.temperature2mMin[index]} ${dailyUnits.temperature2mMin}",
                    temperatureMax = "${daily.temperature2mMax[index]} ${dailyUnits.temperature2mMax}",
                    sunriseTime = LocalDateTime.parse(daily.sunrise[index]),
                    sunsetTime = LocalDateTime.parse(daily.sunset[index])
                )
                list.add(weatherInfo)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to map weather info: ${e.message}", e)
        }
        return list
    }
}