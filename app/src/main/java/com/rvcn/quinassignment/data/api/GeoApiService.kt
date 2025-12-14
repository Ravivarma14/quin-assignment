package com.rvcn.quinassignment.data.api

import com.rvcn.quinassignment.data.model.CitySearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GeoApiService {

    @GET("cities")
    suspend fun searchCities(
        @Query("namePrefix") query: String,
        @Query("limit") limit: Int =10
    ) : CitySearchResponse
}