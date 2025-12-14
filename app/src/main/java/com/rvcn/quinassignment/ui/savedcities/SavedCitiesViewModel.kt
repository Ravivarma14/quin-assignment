package com.rvcn.quinassignment.ui.savedcities

import androidx.lifecycle.ViewModel
import com.rvcn.quinassignment.data.repository.CityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

@HiltViewModel
class SavedCitiesViewModel @Inject constructor(
    private val repository: CityRepository
) : ViewModel() {

    val savedCities = flow {
        emit(repository.getSavedCities())
    }
}