package com.emapps.simpleweatherapp.presentation.weather_detail

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emapps.simpleweatherapp.domain.model.WeatherResponse
import com.emapps.simpleweatherapp.domain.usecase.FetchWeatherDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.Dispatcher
import javax.inject.Inject

private const val TAG = "WeatherDetailViewModel"

data class WeatherDetailUiState(
    val weatherResponse: WeatherResponse? = null,
    val error: String? = null,
    val isLoading: Boolean = true,
)

@HiltViewModel
class WeatherDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val fetchWeatherDetailUseCase: FetchWeatherDetailUseCase
) : ViewModel() {

    private val cityId: Long = checkNotNull(savedStateHandle[WeatherDetailDestination.itemIdArg])

    private val _uiState = MutableStateFlow(WeatherDetailUiState())
    val uiState: StateFlow<WeatherDetailUiState> = _uiState

    //TODO: missing error handling
    init {
        Log.d(TAG, "cityId: $cityId")
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.update {
                it.copy(
                    isLoading = true
                )
            }
            val weatherResponse = fetchWeatherDetailUseCase.fetchWeatherDetail(cityId, UNITS_CELSIUS)
            if (weatherResponse != null) {
                _uiState.update {
                    it.copy(
                        weatherResponse = weatherResponse,
                        isLoading = false
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        error = "",
                        isLoading = false
                    )
                }
            }
        }
    }

    companion object {
        private const val UNITS_CELSIUS = "metric"
    }
}