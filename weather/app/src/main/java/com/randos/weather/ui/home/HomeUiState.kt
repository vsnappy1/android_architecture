package com.randos.weather.ui.home

import com.randos.domain.model.WeatherInfo
import com.randos.domain.type.NetworkResponse

data class HomeUiState(
    val networkResponse: NetworkResponse<List<WeatherInfo>> = NetworkResponse.Loading
)