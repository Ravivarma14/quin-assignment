package com.rvcn.quinassignment.data.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val query: String,
    val cityName: String,
    val lat: Double,
    val lon: Double,
    val searchedAt: Long = System.currentTimeMillis()
)