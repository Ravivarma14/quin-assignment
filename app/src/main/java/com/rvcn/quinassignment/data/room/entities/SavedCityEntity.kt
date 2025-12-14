package com.rvcn.quinassignment.data.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity("saved_cities")
data class SavedCityEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val name: String,
    val lat: Double,
    val lon: Double
)
