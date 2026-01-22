package com.randos.data.model

import com.google.gson.annotations.SerializedName

internal data class WeatherInfo(
    val latitude: Double,
    val longitude: Double,
    @SerializedName("generationtime_ms")
    val generationTimeMs: Double,
    @SerializedName("utc_offset_seconds")
    val utcOffsetSeconds: Long,
    val timezone: String,
    @SerializedName("timezone_abbreviation")
    val timezoneAbbreviation: String,
    val elevation: Long,
    @SerializedName("daily_units")
    val dailyUnits: DailyUnits,
    val daily: Daily,
)
