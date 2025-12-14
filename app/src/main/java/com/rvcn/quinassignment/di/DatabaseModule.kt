package com.rvcn.quinassignment.di

import android.content.Context
import androidx.room.Room
import com.rvcn.quinassignment.data.room.AppDatabase
import com.rvcn.quinassignment.data.room.DAO.CityDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "weather_info").build()

    @Provides
    fun provideCityDao(db: AppDatabase): CityDao = db.cityDao()
}