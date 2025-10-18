package com.emapps.simpleweatherapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emapps.simpleweatherapp.domain.model.City
import com.emapps.simpleweatherapp.domain.usecase.AddCityWeatherUseCase
import com.emapps.simpleweatherapp.domain.usecase.GetCitiesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TAG = "HomeViewModel"

data class HomeUiState(
    val cities: List<City> = emptyList(),
    val error: String? = null,
    val isLoading: Boolean = false,
    var showBottomSheet: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val addCityWeatherUseCase: AddCityWeatherUseCase,
    private val getCitiesUseCase: GetCitiesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        viewModelScope.launch {
            getCitiesUseCase.invoke()
                .onStart {
                    _uiState.update {
                        it.copy(
                            isLoading = true
                        )
                    }
                }
                .catch { e ->
                    _uiState.update {
                        it.copy(
                            error = e.message,
                            isLoading = false
                        )
                    }
                }
                .collect { cities ->
                    _uiState.update {
                        it.copy(
                            cities = cities,
                            isLoading = false
                        )
                    }
                }
        }
    }

    fun fetchWeather(cityName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    showBottomSheet = false
                )
            }
            addCityWeatherUseCase.fetchCityWeather(cityName, UNITS_CELSIUS)
            _uiState.update {
                it.copy(
                    isLoading = false
                )
            }
        }
    }

    fun updateBottomSheet(visible: Boolean) {
        _uiState.update {
            it.copy(
                showBottomSheet = visible
            )
        }
    }

    companion object {
        private const val UNITS_CELSIUS = "metric"
    }
}