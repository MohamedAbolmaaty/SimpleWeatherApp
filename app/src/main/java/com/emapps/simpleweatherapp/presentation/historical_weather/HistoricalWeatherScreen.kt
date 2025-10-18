package com.emapps.simpleweatherapp.presentation.historical_weather

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
import com.emapps.simpleweatherapp.data.local.entity.HistoricalWeatherEntity
import com.emapps.simpleweatherapp.presentation.navigation.NavigationDestination
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object HistoricalWeatherDestination : NavigationDestination {
    override val route = "historical_data"
    override val titleRes = R.string.historical_weather
    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}

@Composable
fun HistoricalWeatherScreen(
    historicalWeatherViewModel: HistoricalWeatherViewModel = hiltViewModel()
) {
    val historicalWeatherUiState = historicalWeatherViewModel.uiState.collectAsStateWithLifecycle().value

    Scaffold { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            when {
                historicalWeatherUiState.historicalWeatherItems.isNotEmpty() -> {
                    HistoricalWeatherList(historicalWeatherUiState.historicalWeatherItems)
                }
            }
        }
    }
}

@Composable
fun HistoricalWeatherList(
    historicalWeatherItems: List<HistoricalWeatherEntity>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
    ) {
        items(historicalWeatherItems) {
            HistoricalWeatherItem(
                historicalWeatherEntity = it,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun HistoricalWeatherItem(
    historicalWeatherEntity: HistoricalWeatherEntity,
    modifier: Modifier = Modifier
) {
    val iconUrl =
        "https://openweathermap.org/img/wn/${historicalWeatherEntity.icon}@4x.png"

    Row(
        modifier = modifier.fillMaxWidth()
    ) {
        AsyncImage(
            model = ImageRequest.Builder(
                context = LocalContext.current
            )
                .data(iconUrl)
                .build(),
            contentDescription = historicalWeatherEntity.description,
            error = painterResource(R.drawable.ic_broken_image),
            modifier = Modifier.size(40.dp),
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
        )
        Column {
            Text(
                text = formatUnixTime(historicalWeatherEntity.date),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
                fontWeight = FontWeight.Normal,
                fontSize = 9.sp
            )
            Text(
                text = "${historicalWeatherEntity.description}, ${
                    stringResource(
                        R.string.temperature_celsius,
                        historicalWeatherEntity.temperature.toInt()
                    )
                }",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.scrim,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp
            )
        }
    }
}

fun formatUnixTime(unixTime: Long): String {
    val date = Date(unixTime * 1000)

    val simpleDateFormat = SimpleDateFormat("dd.MM.yyyy - HH:mm", Locale.getDefault())
    simpleDateFormat.timeZone = TimeZone.getDefault()

    return simpleDateFormat.format(date)
}