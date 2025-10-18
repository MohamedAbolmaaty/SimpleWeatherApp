package com.emapps.simpleweatherapp.di

import com.emapps.simpleweatherapp.BuildConfig
import com.emapps.simpleweatherapp.data.local.LocalDataSource
import com.emapps.simpleweatherapp.data.local.dao.CityDao
import com.emapps.simpleweatherapp.data.local.dao.HistoricalWeatherDao
import com.emapps.simpleweatherapp.data.remote.RemoteDataSource
import com.emapps.simpleweatherapp.data.remote.WeatherApi
import com.emapps.simpleweatherapp.data.repository.CityWeatherRepositoryImpl
import com.emapps.simpleweatherapp.domain.repository.CityWeatherRepository
import com.emapps.simpleweatherapp.domain.usecase.AddCityWeatherUseCase
import com.emapps.simpleweatherapp.domain.usecase.FetchWeatherDetailUseCase
import com.emapps.simpleweatherapp.domain.usecase.GetCitiesUseCase
import com.emapps.simpleweatherapp.domain.usecase.GetWeatherHistoricalUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocalDataSource(
        cityDao: CityDao,
        historicalWeatherDao: HistoricalWeatherDao
    ): LocalDataSource = LocalDataSource(cityDao, historicalWeatherDao)

    @Provides
    @Singleton
    fun provideRemoteDataSource(api: WeatherApi): RemoteDataSource =
        RemoteDataSource(api, BuildConfig.API_KEY)

    @Provides
    @Singleton
    fun provideRepository(local: LocalDataSource, remote: RemoteDataSource): CityWeatherRepository =
        CityWeatherRepositoryImpl(local, remote)

    @Provides
    fun provideGetWeatherUseCase(repo: CityWeatherRepository): AddCityWeatherUseCase =
        AddCityWeatherUseCase(repo)

    @Provides
    fun provideGetCitiesUseCase(repo: CityWeatherRepository): GetCitiesUseCase =
        GetCitiesUseCase(repo)

    @Provides
    fun provideFetchWeatherDetailUseCase(repo: CityWeatherRepository): FetchWeatherDetailUseCase =
        FetchWeatherDetailUseCase(repo)

    @Provides
    fun provideGetWeatherHistoricalUseCase(repo: CityWeatherRepository): GetWeatherHistoricalUseCase =
        GetWeatherHistoricalUseCase(repo)
}