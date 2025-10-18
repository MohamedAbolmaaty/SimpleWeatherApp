package com.emapps.simpleweatherapp.domain.usecase

import com.emapps.simpleweatherapp.domain.repository.CityWeatherRepository
import javax.inject.Inject

class FetchWeatherDetailUseCase @Inject constructor(
    private val repo: CityWeatherRepository
) {
    suspend fun fetchWeatherDetail(cityId: Long, units: String) = repo.fetchWeatherDetail(cityId, units)
}