package com.example.storm.ui.viewmodels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.storm.StormApplication
import com.example.storm.data.repositories.NetworkOpenWeatherAPIRepository
import com.example.storm.network.MapboxAPI
import com.example.storm.network.OpenWeatherAPI
import com.example.storm.serializers.OpenWeatherAPIResponse
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY

/**
 * UI State for the Open Weather API Service
 */
sealed interface OpenWeatherUIState {
    data class Success(val response: OpenWeatherAPIResponse) : OpenWeatherUIState
    object Error : OpenWeatherUIState
    object Loading : OpenWeatherUIState
    object  NotStarted : OpenWeatherUIState
}

class OpenWeatherAPIViewModel(
    private val openWeatherAPIRepository: NetworkOpenWeatherAPIRepository
) : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var openWeatherUIState: OpenWeatherUIState by mutableStateOf(
        OpenWeatherUIState.NotStarted
    )
        private set

    fun getWeatherData(latitude: String, longitude: String, language: String) {
        viewModelScope.launch {
            openWeatherUIState = OpenWeatherUIState.Loading
            openWeatherUIState = try {
                val result = OpenWeatherAPI
                    .retrofitService
                    .getWeatherData(latitude, longitude, language)
                OpenWeatherUIState.Success(result)
            } catch (e: IOException) {
                Log.e("API ERROR", e.stackTraceToString())
                OpenWeatherUIState.Error
            } catch (e: HttpException) {
                Log.e("API ERROR", e.stackTraceToString())
                OpenWeatherUIState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as StormApplication)
                val openWeatherAPIRepository = application.container.openWeatherAPIRepository
                OpenWeatherAPIViewModel(openWeatherAPIRepository)
            }
        }
    }
}
