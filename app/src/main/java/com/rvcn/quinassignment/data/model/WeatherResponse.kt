package com.rvcn.quinassignment.data.model

data class WeatherResponse(
    val weather: List<WeatherInfo>,
    val main: MainInfo,
    val wind: WindInfo,
    val name: String,
    val timezone: Int
)

data class WeatherInfo(
    val main: String,
    val description: String,
    val icon: String
)

data class MainInfo(
    val temp: Double,
    val feels_like: Double,
    val humidity: Int
)

data class WindInfo(
    val speed: Double
)
