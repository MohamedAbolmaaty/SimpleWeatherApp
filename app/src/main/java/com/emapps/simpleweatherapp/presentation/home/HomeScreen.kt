package com.emapps.simpleweatherapp.presentation.home

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.emapps.simpleweatherapp.R
import com.emapps.simpleweatherapp.domain.model.City
import com.emapps.simpleweatherapp.presentation.navigation.NavigationDestination

private const val TAG = "HomeScreen"

object HomeDestination : NavigationDestination {
    override val route = "home"
    override val titleRes = R.string.app_name

}

//TODO: missing values resource
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navigateToWeatherDetail: (Long) -> Unit,
    navigateToHistoricalWeather: (Long) -> Unit,
    homeViewModel: HomeViewModel = hiltViewModel()
) {
    val sheetState = rememberModalBottomSheetState()
    var newCity by remember { mutableStateOf("") }
    val homeUiState = homeViewModel.uiState.collectAsStateWithLifecycle().value

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            AddCityButton(onclick = {
                homeViewModel.updateBottomSheet(visible = true)
            })
        }
    ) { innerPadding ->
        when {
            homeUiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(48.dp),
                        color = MaterialTheme.colorScheme.primary,
                        strokeWidth = 4.dp
                    )
                }
            }

            !homeUiState.isLoading && homeUiState.cities.isNotEmpty() -> {
                Log.d(TAG, "cities: ${homeUiState.cities.size}")
                CitiesListScreen(
                    cities = homeUiState.cities,
                    onItemClick = { navigateToWeatherDetail(it.id) },
                    onInfoClick = { navigateToHistoricalWeather(it.id) },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            else -> {
                NoCities()
            }
        }
    }

    if (homeUiState.showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { homeViewModel.updateBottomSheet(visible = false) },
            sheetState = sheetState,
            shape = RoundedCornerShape(0.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                TextField(
                    value = newCity,
                    onValueChange = { newCity = it },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        errorContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Black,
                        unfocusedIndicatorColor = Color.Gray,
                    ),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.search_24_px),
                            contentDescription = stringResource(R.string.add_city)
                        )
                    },
                    placeholder = {
                        Text(text = stringResource(R.string.search_for_cities))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    singleLine = true
                )
                Button(
                    onClick = {
                        homeViewModel.fetchWeather(newCity)
                    },
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp)
                ) {
                    Text(text = stringResource(R.string.search))
                }
            }
        }
    }
}

@Composable
fun CitiesListScreen(
    cities: List<City>,
    onItemClick: (City) -> Unit,
    onInfoClick: (City) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
    ) {
        items(cities) {
            CityItem(
                city = it,
                onInfoClick = onInfoClick,
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        onItemClick(it)
                    }
            )
        }
    }
}

//TODO: missing values resource
@Composable
fun CityItem(
    city: City,
    onInfoClick: (City) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Image(
            painter = painterResource(R.drawable.location_city_24_px),
            contentDescription = null,
            modifier = Modifier.padding(4.dp)
        )
        Text(
            text = "${city.name}, ${city.country}",
            modifier = Modifier.weight(1f)
                .padding(4.dp),
        )
        Image(
            painter = painterResource(R.drawable.info_24_px),
            contentDescription = stringResource(R.string.historical_weather),
            modifier = Modifier
                .padding(4.dp)
                .clickable {
                    onInfoClick(city)
                }
        )
    }
}

//TODO: missing values resource
@Composable
fun AddCityButton(
    onclick: () -> Unit
) {
    ExtendedFloatingActionButton(
        onClick = onclick,
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = Color.White,
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 6.dp,
            pressedElevation = 8.dp
        ),
        icon = {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "",
                tint = Color.White
            )
        },
        text = {
            Text(
                text = stringResource(R.string.add_city),
                color = Color.White,
                fontSize = 14.sp
            )
        }
    )
}

@Composable
fun NoCities(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.no_cities_added),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            fontWeight = FontWeight.Normal,
            fontSize = 20.sp
        )
    }
}