package com.randos.data.model

import com.google.gson.annotations.SerializedName

internal data class DailyUnits(
    val time: String,
    val sunrise: String,
    val sunset: String,
    @SerializedName("rain_sum")
    val rainSum: String,
    @SerializedName("showers_sum")
    val showersSum: String,
    @SerializedName("snowfall_sum")
    val snowfallSum: String,
    @SerializedName("precipitation_sum")
    val precipitationSum: String,
    @SerializedName("temperature_2m_max")
    val temperature2mMax: String,
    @SerializedName("temperature_2m_min")
    val temperature2mMin: String,
)