package com.rvcn.quinassignment.di

import com.rvcn.quinassignment.BuildConfig
import com.rvcn.quinassignment.data.api.GeoApiService
import com.rvcn.quinassignment.data.api.WeatherApiService
import com.rvcn.quinassignment.di.GeoOkHttp
import com.rvcn.quinassignment.di.GeoRetrofit
import com.rvcn.quinassignment.di.WeatherRetrofit
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule{

    @Provides
    fun provideLogger(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }


    @Provides
    fun provideGeoHeaderIntercepto(): Interceptor {
        return Interceptor{chain ->
            val original= chain.request()
            val request = original.newBuilder()
                .addHeader("X-RapidAPI-Key", BuildConfig.GEO_API_KEY)
                .addHeader("X-RapidAPI-Host", "wft-geo-db.p.rapidapi.com")
                .build()

            chain.proceed(request)
        }
    }

    @Provides
    fun provideOkhttp(logger: HttpLoggingInterceptor) : OkHttpClient =
        OkHttpClient.Builder().addInterceptor(logger).build()

    @Provides
    @GeoOkHttp
    fun provideGeoOkhttp(logger: HttpLoggingInterceptor, geoHeaderInterceptor: Interceptor): OkHttpClient =
        OkHttpClient.Builder().addInterceptor(logger).addInterceptor(geoHeaderInterceptor).build()


    @Provides
    @Singleton
    @WeatherRetrofit
    fun provideWeatherRetrofit(client: OkHttpClient) : Retrofit =
        Retrofit.Builder().baseUrl(BuildConfig.WEATHER_BASE_URL).client(client).addConverterFactory(GsonConverterFactory.create()).build()

    @Provides
    @Singleton
    @GeoRetrofit
    fun provideGeoRetrofit(@GeoOkHttp client: OkHttpClient) : Retrofit =
        Retrofit.Builder().baseUrl(BuildConfig.GEO_BASE_URL).client(client).addConverterFactory(GsonConverterFactory.create()).build()


    @Provides
    @Singleton
    fun provideGeoApiService(@GeoRetrofit retrofit: Retrofit): GeoApiService{
        return retrofit.create<GeoApiService>(GeoApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideWeatherApiService(@WeatherRetrofit retrofit: Retrofit): WeatherApiService{
        return  retrofit.create<WeatherApiService>(WeatherApiService::class.java)
    }
}