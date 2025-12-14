package com.rvcn.quinassignment.data.repository

import com.rvcn.quinassignment.BuildConfig
import com.rvcn.quinassignment.data.api.WeatherApiService
import com.rvcn.quinassignment.data.model.WeatherResponse
import javax.inject.Inject

class WeatherRepository @Inject constructor(
    private val weatherApiService: WeatherApiService
) {

    suspend fun getWeather(lat: Double, lon: Double): WeatherResponse {
        return weatherApiService.getWeather(
            lat = lat,
            lon = lon,
            apiKey = BuildConfig.WEATHER_API_KEY
        )
    }
}