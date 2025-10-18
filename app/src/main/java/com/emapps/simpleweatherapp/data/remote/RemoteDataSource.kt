package com.emapps.simpleweatherapp.data.remote

import android.util.Log
import com.emapps.simpleweatherapp.domain.model.WeatherResponse
import javax.inject.Inject

private const val TAG = "RemoteDataSource"

class RemoteDataSource @Inject constructor(
    private val api: WeatherApi,
    private val apiKey: String
) {
    suspend fun fetchCityWeather(cityName: String, units: String): WeatherResponse? {
        return try {
            api.fetchCityWeather(cityName, units, apiKey)
        } catch (exception: Exception) {
            Log.e(
                TAG,
                exception.message,
                exception
            )
            null
        }
    }

    suspend fun fetchWeatherDetail(cityId: Long, units: String): WeatherResponse? {
        return try {
            api.fetchWeatherDetail(cityId, units, apiKey)
        } catch (exception: Exception) {
            Log.e(
                TAG,
                exception.message,
                exception
            )
            null
        }
    }
}