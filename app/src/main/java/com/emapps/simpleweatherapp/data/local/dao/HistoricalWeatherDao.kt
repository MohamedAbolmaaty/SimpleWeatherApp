package com.emapps.simpleweatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.emapps.simpleweatherapp.data.local.database.CITY_TABLE_NAME
import com.emapps.simpleweatherapp.data.local.entity.HistoricalWeatherEntity
import com.emapps.simpleweatherapp.domain.model.HistoricalWeatherItem
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoricalWeatherDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistoricalWeather(historicalWeatherEntity: HistoricalWeatherEntity)

    @Transaction
    @Query("SELECT * FROM $CITY_TABLE_NAME WHERE id = :cityId")
    suspend fun getCityHistoricalData(cityId: Long): HistoricalWeatherItem
}