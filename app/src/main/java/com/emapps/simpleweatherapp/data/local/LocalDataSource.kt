package com.emapps.simpleweatherapp.data.local

import androidx.compose.ui.res.stringResource
import com.emapps.simpleweatherapp.R
import com.emapps.simpleweatherapp.data.local.dao.CityDao
import com.emapps.simpleweatherapp.data.local.dao.HistoricalWeatherDao
import com.emapps.simpleweatherapp.data.local.entity.CityEntity
import com.emapps.simpleweatherapp.data.local.entity.HistoricalWeatherEntity
import com.emapps.simpleweatherapp.domain.model.City
import com.emapps.simpleweatherapp.domain.model.HistoricalWeatherItem
import com.emapps.simpleweatherapp.domain.model.WeatherResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LocalDataSource @Inject constructor(
    private val cityDao: CityDao,
    private val historicalWeatherDao: HistoricalWeatherDao
) {
    //TODO: missing data mappers
    fun getCities(): Flow<List<City>> =
        cityDao.getAllCities().map { entities -> entities.map { City(it.id, it.name, it.country) } }

    suspend fun addCity(city: City) = cityDao.insertCity(
        CityEntity(
            id = city.id,
            name = city.name, country = city.country
        )
    )

    suspend fun addHistoricalWeatherItem(weatherResponse: WeatherResponse) = historicalWeatherDao.insertHistoricalWeather(
        HistoricalWeatherEntity(
            date = weatherResponse.dt,
            icon = weatherResponse.weather.firstOrNull()?.icon ?: "",
            description = weatherResponse.weather.firstOrNull()?.main ?: "",
            temperature = weatherResponse.main.temp,
            cityId = weatherResponse.id
        )
    )

    fun getHistoricalWeather(cityId: Long): Flow<HistoricalWeatherItem> = flow {
        emit(historicalWeatherDao.getCityHistoricalData(cityId))
    }
}