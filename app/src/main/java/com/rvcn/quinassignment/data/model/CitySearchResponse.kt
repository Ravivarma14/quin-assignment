package com.rvcn.quinassignment.data.model


data class CitySearchResponse (
    val data: List<CityItem>
    )

data class CityItem(
        val id: String,
    val city: String,
    val country: String,
    val latitude: Double,
    val longitude: Double
)