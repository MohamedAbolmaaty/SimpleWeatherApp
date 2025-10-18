package com.emapps.simpleweatherapp.presentation.historical_weather

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emapps.simpleweatherapp.data.local.entity.HistoricalWeatherEntity
import com.emapps.simpleweatherapp.domain.usecase.GetWeatherHistoricalUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TAG = "HistoricalWeatherViewModel"

data class HistoricalWeatherUiState(
    val historicalWeatherItems: List<HistoricalWeatherEntity> = emptyList()
)

@HiltViewModel
class HistoricalWeatherViewModel @Inject constructor(
    private val weatherHistoricalUseCase: GetWeatherHistoricalUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HistoricalWeatherUiState())
    val uiState: StateFlow<HistoricalWeatherUiState> = _uiState

    init {
        Log.d(TAG, "HistoricalWeatherViewModel: init")
        viewModelScope.launch(Dispatchers.IO) {
            weatherHistoricalUseCase.invoke(2643743L)
                .onStart {
                    Log.d(TAG, "HistoricalWeatherFlow: Start")
                }.catch {
                    Log.d(TAG, "HistoricalWeatherFlow: Error")
                }
                .collect { historicalWeatherItem ->
                    Log.d(TAG, "historicalData: ${historicalWeatherItem.historicalData.size}")
                    _uiState.update {
                        it.copy(
                            historicalWeatherItems = historicalWeatherItem.historicalData
                        )
                    }
                }
        }
    }
}