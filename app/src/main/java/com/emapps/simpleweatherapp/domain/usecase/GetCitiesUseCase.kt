package com.emapps.simpleweatherapp.domain.usecase

import com.emapps.simpleweatherapp.domain.model.City
import com.emapps.simpleweatherapp.domain.repository.CityWeatherRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCitiesUseCase @Inject constructor(
    private val repo: CityWeatherRepository
) {
    operator fun invoke(): Flow<List<City>> = repo.getCities()
}