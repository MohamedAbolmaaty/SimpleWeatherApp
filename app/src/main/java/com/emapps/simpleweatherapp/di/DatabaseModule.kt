package com.emapps.simpleweatherapp.di

import android.content.Context
import com.emapps.simpleweatherapp.data.local.dao.CityDao
import com.emapps.simpleweatherapp.data.local.dao.HistoricalWeatherDao
import com.emapps.simpleweatherapp.data.local.database.WeatherDB
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideWeatherDatabase(@ApplicationContext context: Context): WeatherDB {
        return WeatherDB.buildDatabase(context)
    }

    @Provides
    @Singleton
    fun provideCityDao(database: WeatherDB): CityDao {
        return database.cityDao()
    }

    @Provides
    @Singleton
    fun provideHistoricalWeatherDao(database: WeatherDB): HistoricalWeatherDao {
        return database.historicalWeatherDao()
    }
}