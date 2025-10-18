package com.emapps.simpleweatherapp.domain.usecase

import com.emapps.simpleweatherapp.domain.model.HistoricalWeatherItem
import com.emapps.simpleweatherapp.domain.repository.CityWeatherRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetWeatherHistoricalUseCase @Inject constructor(
    private val repo: CityWeatherRepository
) {
    operator fun invoke(cityId: Long): Flow<HistoricalWeatherItem> = repo.getHistoricalWeather(cityId)
}