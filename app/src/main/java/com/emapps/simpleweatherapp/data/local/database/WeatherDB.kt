package com.emapps.simpleweatherapp.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.emapps.simpleweatherapp.data.local.dao.CityDao
import com.emapps.simpleweatherapp.data.local.dao.HistoricalWeatherDao
import com.emapps.simpleweatherapp.data.local.entity.CityEntity
import com.emapps.simpleweatherapp.data.local.entity.HistoricalWeatherEntity

const val DATABASE_VERSION = 1

@Database(
    entities = [CityEntity::class, HistoricalWeatherEntity::class],
    version = DATABASE_VERSION,
    exportSchema = false
)
abstract class WeatherDB : RoomDatabase() {

    abstract fun cityDao(): CityDao

    abstract fun historicalWeatherDao(): HistoricalWeatherDao

    companion object {
        private const val DATABASE_NAME = "WeatherDatabase"

        fun buildDatabase(context: Context): WeatherDB {
            return Room.databaseBuilder(
                context,
                WeatherDB::class.java,
                DATABASE_NAME
            ).build()
        }
    }
}