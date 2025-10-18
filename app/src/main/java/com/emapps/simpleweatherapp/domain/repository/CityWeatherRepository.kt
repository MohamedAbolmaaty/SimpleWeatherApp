package com.emapps.simpleweatherapp.domain.repository

import com.emapps.simpleweatherapp.domain.model.City
import com.emapps.simpleweatherapp.domain.model.HistoricalWeatherItem
import com.emapps.simpleweatherapp.domain.model.WeatherResponse
import kotlinx.coroutines.flow.Flow

interface CityWeatherRepository {
    fun getCities(): Flow<List<City>>
    suspend fun fetchCityWeather(cityName: String, units: String): WeatherResponse?
    suspend fun fetchWeatherDetail(cityId: Long, units: String): WeatherResponse?
    fun getHistoricalWeather(cityId: Long): Flow<HistoricalWeatherItem>
}