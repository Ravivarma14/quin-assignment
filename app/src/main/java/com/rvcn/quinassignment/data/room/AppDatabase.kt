package com.rvcn.quinassignment.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rvcn.quinassignment.data.room.DAO.CityDao
import com.rvcn.quinassignment.data.room.entities.SavedCityEntity
import com.rvcn.quinassignment.data.room.entities.SearchHistoryEntity


@Database(entities = [SearchHistoryEntity::class, SavedCityEntity::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase(){
    abstract fun cityDao(): CityDao
}