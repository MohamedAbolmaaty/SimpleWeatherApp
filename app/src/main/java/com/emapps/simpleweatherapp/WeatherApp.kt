package com.emapps.simpleweatherapp

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.emapps.simpleweatherapp.presentation.navigation.WeatherNavHost

@Composable
fun WeatherApp(navController: NavHostController = rememberNavController()) {
    WeatherNavHost(navController = navController)
}