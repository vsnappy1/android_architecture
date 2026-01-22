package com.randos.weather.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.randos.domain.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val weatherRepository: WeatherRepository
) : ViewModel() {

    private val _state = MutableLiveData(HomeUiState())
    val state: LiveData<HomeUiState> = _state

    init {
        fetchWeather()
    }

    fun fetchWeather() {
        viewModelScope.launch {
            val response = weatherRepository.getWeatherData(52.52, 13.41, 7)
            _state.value = HomeUiState(networkResponse = response)
        }
    }
}
