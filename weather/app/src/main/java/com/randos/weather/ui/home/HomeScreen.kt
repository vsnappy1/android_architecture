package com.randos.weather.ui.home

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.randos.domain.model.WeatherInfo
import com.randos.domain.type.NetworkResponse

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.observeAsState(HomeUiState())
    HomeScreen(modifier = modifier, state = state, onGrantLocationPermission = {
        viewModel.updateLocationPermission()
    })
}

@Composable
private fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeUiState = HomeUiState(),
    onGrantLocationPermission: () -> Unit = {}
) {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        if (it) {
            onGrantLocationPermission()
        }
    }
    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier
                .padding(bottom = 16.dp)
                .fillMaxWidth(),
            text = "Location: %.5f, %.5f".format(state.location.latitude, state.location.longitude),
            fontWeight = FontWeight.Bold
        )
        when (val response = state.networkResponse) {
            NetworkResponse.Loading -> {
                CircularProgressIndicator()
            }

            is NetworkResponse.Success<List<WeatherInfo>> -> {
                WeatherInfo(weatherInfos = response.data)
            }

            is NetworkResponse.Error -> {
                Text(text = "Error: ${response.message}")
            }
        }
        if (!state.isLocationPermissionGranted) {
            Button(
                modifier = Modifier.padding(top = 16.dp),
                onClick = {
                    launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }) {
                Text(text = "Grant Location Permission")
            }
            LaunchedEffect(Unit) {
                launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }
}

@Composable
private fun WeatherInfo(weatherInfos: List<WeatherInfo>) {
    val today = weatherInfos.firstOrNull()

    if (today == null) {
        Text(text = "No weather data available")
        return
    }

    TodayWeatherInfo(today)
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(weatherInfos.drop(1)) {
            DayWeatherInfo(it)
        }
    }
}

@Composable
private fun TodayWeatherInfo(today: WeatherInfo) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                MaterialTheme.shapes.medium
            )
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = "Rain\n${today.rain}")
            HorizontalDivider(modifier = Modifier.width(30.dp))
            Text(text = "Showers\n${today.showers}")
            HorizontalDivider(modifier = Modifier.width(30.dp))
            Text(text = "Snowfall\n${today.snowfall}")
        }
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = today.temperatureMax,
                style = MaterialTheme.typography.headlineMedium
            )
            HorizontalDivider(modifier = Modifier.width(100.dp))
            Text(
                text = today.temperatureMin,
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "Precipitation\n${today.precipitation}",
                textAlign = TextAlign.End
            )
            HorizontalDivider(modifier = Modifier.width(30.dp))
            Text(text = "Sunrise\n${today.sunriseTime.toLocalTime()}")
            HorizontalDivider(modifier = Modifier.width(30.dp))
            Text(text = "Sunset\n${today.sunsetTime.toLocalTime()}")
        }
    }
}

@Composable
private fun DayWeatherInfo(today: WeatherInfo) {
    Column(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                MaterialTheme.shapes.small
            )
            .padding(8.dp)
    ) {
        val day = today.date.dayOfWeek.name.lowercase()
        Text(text = day.replaceFirstChar { it.uppercase() })
        Text(
            text = "${today.temperatureMax}/${today.temperatureMin}",
            style = MaterialTheme.typography.titleMedium
        )
        Text(text = "Rain\n${today.rain}")
        Text(text = "Showers\n${today.showers}")
        Text(text = "Snowfall\n${today.snowfall}")
        Text(text = "Precipitation\n${today.precipitation}")
    }
}

@Preview(showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(state = HomeUiState())
}