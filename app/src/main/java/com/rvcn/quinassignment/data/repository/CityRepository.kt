package com.rvcn.quinassignment.data.repository

import com.rvcn.quinassignment.data.api.GeoApiService
import com.rvcn.quinassignment.data.model.CityItem
import com.rvcn.quinassignment.data.model.CitySearchResponse
import com.rvcn.quinassignment.data.room.DAO.CityDao
import com.rvcn.quinassignment.data.room.entities.SavedCityEntity
import com.rvcn.quinassignment.data.room.entities.SearchHistoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CityRepository @Inject constructor(
    private val geoApiService: GeoApiService,
    private val dao: CityDao
) {

    /*suspend fun searchCities(query: String)=
        geoApiService.searchCities(query)

    suspend fun saveSearchQuery(query: String){
        dao.addSearch(SearchHistoryEntity(query = query))
    }

    suspend fun getSearchHistory()= dao.getSearchHistory()

    suspend fun saveCity(city: SavedCityEntity){
        dao.saveCity(city)
    }

    suspend fun getSavedCities()= dao.getSavedCities()
*/
    /* -----------------------------
       GEO SEARCH (API)
     ----------------------------- */

    suspend fun searchCities(query: String): CitySearchResponse {
        return geoApiService.searchCities(query)
    }

    suspend fun saveSearchResult(
        query: String,
        city: CityItem
    ) {
        dao.addSearch(
            SearchHistoryEntity(
                query = query,
                cityName = city.city,
                lat = city.latitude,
                lon = city.longitude,
                searchedAt = System.currentTimeMillis()
            )
        )
    }

    fun getRecentSearches(): Flow<List<SearchHistoryEntity>> {
        return dao.getSearchHistory()
    }

    suspend fun isCitySaved(lat: Double, lon: Double): Boolean {
        return dao.isCitySaved(lat, lon)
    }

    suspend fun saveCity(city: SavedCityEntity) {
        dao.saveCity(city)
    }

    suspend fun getSavedCities(): List<SavedCityEntity> {
        return dao.getSavedCities()
    }
}