package com.randos.weather.ui.home

import com.randos.domain.model.Location
import com.randos.domain.model.WeatherInfo
import com.randos.domain.type.NetworkResponse

data class HomeUiState(
    val isLocationPermissionGranted: Boolean = false,
    val networkResponse: NetworkResponse<List<WeatherInfo>> = NetworkResponse.Loading,
    val location: Location = Location()
)