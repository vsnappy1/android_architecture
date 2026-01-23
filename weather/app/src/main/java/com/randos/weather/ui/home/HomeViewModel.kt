package com.randos.weather.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.randos.domain.manager.LocationTracker
import com.randos.domain.manager.PermissionManager
import com.randos.domain.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val weatherRepository: WeatherRepository,
    private val locationTracker: LocationTracker,
    private val permissionManager: PermissionManager
) : ViewModel() {

    private val _state = MutableLiveData(HomeUiState())
    val state: LiveData<HomeUiState> = _state

    init {
        _state.value = HomeUiState(
            isLocationPermissionGranted = permissionManager.isLocationPermissionGranted()
        )
        if (permissionManager.isLocationPermissionGranted()) {
            fetchWeather()
        }
    }

    fun updateLocationPermission() {
        _state.value = HomeUiState(
            isLocationPermissionGranted = permissionManager.isLocationPermissionGranted()
        )
        if (permissionManager.isLocationPermissionGranted()) {
            fetchWeather()
        }
    }

    fun fetchWeather() {
        viewModelScope.launch {
            locationTracker.locationUpdates().collect { location ->
                val response = weatherRepository.getWeatherData(
                    lat = location.latitude,
                    long = location.longitude,
                    forecastDays = 10
                )
                _state.value = HomeUiState(
                    isLocationPermissionGranted = permissionManager.isLocationPermissionGranted(),
                    networkResponse = response,
                    location = location
                )
            }
        }
    }
}
