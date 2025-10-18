package com.emapps.simpleweatherapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.emapps.simpleweatherapp.presentation.historical_weather.HistoricalWeatherDestination
import com.emapps.simpleweatherapp.presentation.historical_weather.HistoricalWeatherScreen
import com.emapps.simpleweatherapp.presentation.home.HomeDestination
import com.emapps.simpleweatherapp.presentation.home.HomeScreen
import com.emapps.simpleweatherapp.presentation.weather_detail.WeatherDetailDestination
import com.emapps.simpleweatherapp.presentation.weather_detail.WeatherDetailScreen

@Composable
fun WeatherNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier
    ) {
        composable(route = HomeDestination.route) {
            HomeScreen(
                navigateToWeatherDetail = {
                    navController.navigate("${WeatherDetailDestination.route}/${it}")
                },
                navigateToHistoricalWeather = {
                    navController.navigate("${HistoricalWeatherDestination.route}/${it}")
                }
            )
        }
        composable(
            route = WeatherDetailDestination.routWithArgs,
            arguments = listOf(navArgument(WeatherDetailDestination.itemIdArg) {
                type = NavType.LongType
            })
        ) {
            WeatherDetailScreen(
                navigateBack = { navController.navigateUp() }
            )
        }
        composable(
            route = HistoricalWeatherDestination.routeWithArgs,
            arguments = listOf(navArgument(HistoricalWeatherDestination.itemIdArg) {
                type = NavType.LongType
            })
        ) {
            HistoricalWeatherScreen()
        }
    }
}