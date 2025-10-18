package com.emapps.simpleweatherapp.domain.usecase

import com.emapps.simpleweatherapp.domain.repository.CityWeatherRepository
import javax.inject.Inject

class AddCityWeatherUseCase @Inject constructor(
    private val repo: CityWeatherRepository
) {
    suspend fun fetchCityWeather(cityName: String, units: String) = repo.fetchCityWeather(cityName, units)
}