package com.rvcn.quinassignment.ui.search

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rvcn.quinassignment.data.model.CityItem
import com.rvcn.quinassignment.data.repository.CityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: CityRepository
) : ViewModel() {

    private val _cities = MutableStateFlow<List<CityItem>>(emptyList())
    val cities: StateFlow<List<CityItem>> = _cities

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState: StateFlow<UiState> = _uiState

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun searchCities(query: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = repository.searchCities(query)
                _uiState.value = UiState.Success(response.data)
            } catch (e: HttpException) {
                _uiState.value = when (e.code()) {
                    429 -> UiState.Error("Too many requests. Please wait.")
                    else -> UiState.Error("Server error")
                }
            } catch (e: IOException) {
                _uiState.value = UiState.Error("No internet connection")
            }
        }
    }

    fun saveSearchResult(
        query: String,
        city: CityItem
    ) {
        viewModelScope.launch {
            repository.saveSearchResult(query, city)
        }
    }
}

sealed class UiState {
    object Idle : UiState()
    object Loading : UiState()
    data class Success(val data: List<CityItem>) : UiState()
    data class Error(val message: String) : UiState()
}