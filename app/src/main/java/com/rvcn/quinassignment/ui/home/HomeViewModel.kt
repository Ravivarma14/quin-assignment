package com.rvcn.quinassignment.ui.home

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rvcn.quinassignment.data.model.CityItem
import com.rvcn.quinassignment.data.repository.CityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: CityRepository
) : ViewModel() {

    val recentSearches = repository.getRecentSearches()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _searchResult = MutableLiveData<String?>()
    val searchResult: LiveData<String> = _searchResult as LiveData<String>

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun onSearchSubmitted(query: String) {

                if (!query.isEmpty()) {
                    _searchResult.value = query
                } else {
                    _error.value = "No Input"
                }
    }

    fun clearSearchResult(){
        _searchResult.value = null
    }

}