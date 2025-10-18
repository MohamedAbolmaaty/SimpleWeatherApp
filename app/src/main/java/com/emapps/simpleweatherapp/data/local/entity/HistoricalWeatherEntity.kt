package com.emapps.simpleweatherapp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.emapps.simpleweatherapp.data.local.database.HISTORICAL_WEATHER_TABLE_NAME

@Entity(
    tableName = HISTORICAL_WEATHER_TABLE_NAME,
    foreignKeys = [
        ForeignKey(
            entity = CityEntity::class,
            parentColumns = ["id"],
            childColumns = ["cityId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class HistoricalWeatherEntity(
    @PrimaryKey val date: Long,
    val icon: String,
    val description: String,
    val temperature: Double,
    val cityId: Long
)
