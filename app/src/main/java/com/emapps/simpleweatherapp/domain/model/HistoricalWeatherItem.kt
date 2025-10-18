package com.emapps.simpleweatherapp.domain.model

import androidx.room.Embedded
import androidx.room.Relation
import com.emapps.simpleweatherapp.data.local.entity.CityEntity
import com.emapps.simpleweatherapp.data.local.entity.HistoricalWeatherEntity

data class HistoricalWeatherItem(
    @Embedded val city: CityEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "cityId"
    )
    val historicalData: List<HistoricalWeatherEntity>
)
