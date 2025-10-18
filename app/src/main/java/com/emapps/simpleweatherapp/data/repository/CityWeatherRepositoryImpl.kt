package com.emapps.simpleweatherapp.data.repository

import com.emapps.simpleweatherapp.data.local.LocalDataSource
import com.emapps.simpleweatherapp.data.remote.RemoteDataSource
import com.emapps.simpleweatherapp.domain.model.City
import com.emapps.simpleweatherapp.domain.model.WeatherResponse
import com.emapps.simpleweatherapp.domain.repository.CityWeatherRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

private const val TAG = "CityWeatherRepositoryImpl"

class CityWeatherRepositoryImpl @Inject constructor(
    private val local: LocalDataSource,
    private val remote: RemoteDataSource
) : CityWeatherRepository {

    override fun getCities(): Flow<List<City>> = local.getCities()

    override suspend fun fetchCityWeather(cityName: String, units: String): WeatherResponse? {
        val cityWeather = remote.fetchCityWeather(cityName, units)
        if (cityWeather?.id != null) {
            local.addCity(
                City(
                    id = cityWeather.id,
                    name = cityWeather.name,
                    country = cityWeather.sys.country
                )
            )
            local.addHistoricalWeatherItem(cityWeather)
        }
        return cityWeather
    }

    override suspend fun fetchWeatherDetail(cityId: Long, units: String): WeatherResponse? {
        val weatherDetail = remote.fetchWeatherDetail(cityId, units)
        if (weatherDetail != null) {
            local.addHistoricalWeatherItem(weatherDetail)
        }
        return weatherDetail
    }

    override fun getHistoricalWeather(cityId: Long) = local.getHistoricalWeather(cityId)

}