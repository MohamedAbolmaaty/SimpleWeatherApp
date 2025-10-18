package com.emapps.simpleweatherapp.presentation.weather_detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons.Filled
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.emapps.simpleweatherapp.R
import com.emapps.simpleweatherapp.domain.model.WeatherResponse
import com.emapps.simpleweatherapp.presentation.navigation.NavigationDestination

object WeatherDetailDestination : NavigationDestination {
    override val route = "weather_detail"
    override val titleRes = R.string.weather_details
    const val itemIdArg = "itemId"
    val routWithArgs = "$route/{$itemIdArg}"

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherDetailScreen(
    navigateBack: () -> Unit,
    viewModel: WeatherDetailViewModel = hiltViewModel()
) {
    val weatherDetailUiState = viewModel.uiState.collectAsStateWithLifecycle().value

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(
                            imageVector = Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_button)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    navigationIconContentColor = Color.White
                ),
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(innerPadding)
                    .background(MaterialTheme.colorScheme.primary)
                    .height(96.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                //            TopAppBar(
                //                title = { Text("") },
                //                navigationIcon = {
                //                    IconButton(
                //                        onClick = {}
                //                    ) {
                //                        Icon(
                //                            Icons.Default.ArrowBack,
                //                            contentDescription = stringResource(R.string.back),
                //                            tint = Color.White
                //                        )
                //                    }
                //                },
                //                colors = TopAppBarDefaults.topAppBarColors(
                //                    containerColor = Color(0xFF2196F3),
                //                    navigationIconContentColor = Color.White
                //                )
                //            )
                //
                //            Spacer(modifier = Modifier.height(16.dp))

                when {
                    weatherDetailUiState.isLoading -> {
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

                    weatherDetailUiState.weatherResponse != null -> {
                        WeatherDetailCard(
                            weatherDetailUiState.weatherResponse,
                            modifier = Modifier.padding(top = 48.dp)
                        )
                    }
                }

            }
        }
    }
}

//TODO: missing values resource
@Composable
fun WeatherDetailCard(
    weatherResponse: WeatherResponse,
    modifier: Modifier = Modifier
) {
    val iconUrl =
        "https://openweathermap.org/img/wn/${weatherResponse.weather.firstOrNull()?.icon}@4x.png"

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 36.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .height(400.dp)
        ) {
            Text(
                text = "${weatherResponse.name}, ${weatherResponse.sys.country}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.height(48.dp))

            AsyncImage(
                model = ImageRequest.Builder(
                    context = LocalContext.current
                )
                    .data(iconUrl)
                    .build(),
                contentDescription = weatherResponse.weather.firstOrNull()?.description,
                error = painterResource(R.drawable.ic_broken_image),
                modifier = Modifier.size(80.dp),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
            )

            Spacer(modifier = Modifier.height(96.dp))

            WeatherInfoRow(
                stringResource(R.string.description),
                weatherResponse.weather.firstOrNull()?.main
                    ?: stringResource(R.string.not_available)
            )
            WeatherInfoRow(
                stringResource(R.string.temperature),
                stringResource(R.string.temperature_celsius, weatherResponse.main.temp.toInt())
            )
            WeatherInfoRow(
                stringResource(R.string.humidity),
                stringResource(R.string.humidity_value, weatherResponse.main.humidity)
            )
            WeatherInfoRow(
                stringResource(R.string.windspeed),
                stringResource(R.string.windspeed_value, weatherResponse.wind.speed.toInt())
            )
        }
    }
}

//TODO: missing values resource
@Composable
fun WeatherInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Normal,
            fontSize = 20.sp
        )
    }
}