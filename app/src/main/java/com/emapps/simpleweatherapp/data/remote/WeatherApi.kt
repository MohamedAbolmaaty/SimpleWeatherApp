package com.emapps.simpleweatherapp.data.remote

import com.emapps.simpleweatherapp.domain.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("weather")
    suspend fun fetchCityWeather(
        @Query("q") cityName: String,
        @Query("units") units: String,
        @Query("appid") apiKey: String,
    ): WeatherResponse

    @GET("weather")
    suspend fun fetchWeatherDetail(
        @Query("id") cityId: Long,
        @Query("units") units: String,
        @Query("appid") apiKey: String,
    ): WeatherResponse
}