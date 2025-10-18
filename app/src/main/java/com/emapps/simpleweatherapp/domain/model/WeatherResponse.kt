package com.emapps.simpleweatherapp.domain.model

data class WeatherResponse(
    val id: Long,
    val main: Main,
    val weather: List<Weather>,
    val wind: Wind,
    val dt: Long,
    val sys: Sys,
    val name: String,
)
