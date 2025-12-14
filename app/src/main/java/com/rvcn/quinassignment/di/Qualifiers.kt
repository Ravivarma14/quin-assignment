package com.rvcn.quinassignment.di

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class WeatherRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GeoRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GeoOkHttp