package com.randos.domain.model

import java.time.LocalDate
import java.time.LocalDateTime

data class WeatherInfo(
    val date: LocalDate,
    val timeZone: String,
    val rain: String,
    val showers: String,
    val snowfall: String,
    val precipitation: String,
    val temperatureMin: String,
    val temperatureMax: String,
    val sunriseTime: LocalDateTime,
    val sunsetTime: LocalDateTime
)