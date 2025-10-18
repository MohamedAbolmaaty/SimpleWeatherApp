package com.emapps.simpleweatherapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.emapps.simpleweatherapp.data.local.database.CITY_TABLE_NAME

@Entity(tableName = CITY_TABLE_NAME)
data class CityEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val country: String
)
