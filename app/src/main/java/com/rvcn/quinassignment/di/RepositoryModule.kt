package com.rvcn.quinassignment.di

import com.rvcn.quinassignment.data.api.GeoApiService
import com.rvcn.quinassignment.data.api.WeatherApiService
import com.rvcn.quinassignment.data.repository.CityRepository
import com.rvcn.quinassignment.data.repository.WeatherRepository
import com.rvcn.quinassignment.data.room.DAO.CityDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideCityRepository(
        geoApiService: GeoApiService,
        dao: CityDao
    ): CityRepository{
        return CityRepository(geoApiService,dao)
    }

    @Provides
    @Singleton
    fun provideWeatherRepository(
        weatherApiService: WeatherApiService
    ): WeatherRepository{
        return WeatherRepository(weatherApiService)
    }
}