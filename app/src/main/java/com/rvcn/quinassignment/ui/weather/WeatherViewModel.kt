package com.rvcn.quinassignment.ui.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rvcn.quinassignment.data.model.WeatherResponse
import com.rvcn.quinassignment.data.repository.CityRepository
import com.rvcn.quinassignment.data.repository.WeatherRepository
import com.rvcn.quinassignment.data.room.entities.SavedCityEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository,
    private val cityRepo: CityRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun loadWeather(lat: Double, lon: Double) {
        viewModelScope.launch {
            try {
                _uiState.value = WeatherUiState.Loading
                val response = repository.getWeather(lat, lon)
                _uiState.value = WeatherUiState.Success(response)
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error("Failed to load weather")
            }
        }
    }

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved

    fun checkIfCitySaved(lat: Double, lon: Double) {
        viewModelScope.launch {
            _isSaved.value = cityRepo.isCitySaved(lat, lon)
        }
    }

    fun saveCity(
        cityName: String,
        lat: Double,
        lon: Double
    ) {
        viewModelScope.launch {
            cityRepo.saveCity(
                SavedCityEntity(
                    id = 0,
                    name = cityName,
                    lat = lat,
                    lon = lon
                )
            )
            _isSaved.value = true
        }
    }
}

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val data: WeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}