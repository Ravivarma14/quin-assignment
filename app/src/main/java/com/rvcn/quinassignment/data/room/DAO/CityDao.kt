package com.rvcn.quinassignment.data.room.DAO

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rvcn.quinassignment.data.room.entities.SavedCityEntity
import com.rvcn.quinassignment.data.room.entities.SearchHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CityDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addSearch(search: SearchHistoryEntity)

    @Query("SELECT * FROM search_history ORDER BY searchedAt DESC LIMIT 10")
    fun getSearchHistory(): Flow<List<SearchHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCity(city: SavedCityEntity)

    @Query("SELECT * FROM saved_cities")
    suspend fun getSavedCities(): List<SavedCityEntity>

    @Query("SELECT EXISTS(SELECT 1 FROM saved_cities WHERE lat = :lat AND lon = :lon)")
    suspend fun isCitySaved(lat: Double, lon: Double): Boolean
}