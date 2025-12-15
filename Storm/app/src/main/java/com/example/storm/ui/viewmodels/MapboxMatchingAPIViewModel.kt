package com.example.storm.ui.viewmodels

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresExtension
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.storm.StormApplication
import com.example.storm.data.repositories.MapboxAPIRepository
import com.example.storm.data.repositories.NetworkMapboxAPIRepository
import com.example.storm.network.MapboxAPI
import com.example.storm.serializers.Tracepoint
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.example.storm.serializers.MapboxMatchingAPIResponse
import kotlinx.coroutines.Job

/**
 * UI State for the Mapbox Matching API
 */
sealed interface MapboxMatchingUIState {
    data class Success(val response: MapboxMatchingAPIResponse) : MapboxMatchingUIState
    object Error : MapboxMatchingUIState
    object Loading : MapboxMatchingUIState
    object NotStarted : MapboxMatchingUIState
}

class MapboxMatchingAPIViewModel(
    private val mapboxAPIRepository: NetworkMapboxAPIRepository
) : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var mapboxMatchingUIState: MapboxMatchingUIState by mutableStateOf(
        MapboxMatchingUIState.NotStarted
    )
        private set

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    fun getPathNetworkOnTheRoad(profile: String, coordinates: String): Job {
        return viewModelScope.launch {
            mapboxMatchingUIState = MapboxMatchingUIState.Loading
            mapboxMatchingUIState = try {
                val result = MapboxAPI
                    .retrofitService
                    .getPathNetworkOnTheRoadClosestToTheInputTraces(profile, coordinates)
                MapboxMatchingUIState.Success(result)
            } catch (e: IOException) {
                Log.e("API ERROR", e.stackTraceToString())
                MapboxMatchingUIState.Error
            } catch (e: HttpException) {
                Log.e("API ERROR", e.stackTraceToString())
                MapboxMatchingUIState.Error
            }
        }
    }

    companion object{
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as StormApplication)
                val mapboxAPIRepository = application.container.mapboxAPIRepository
                MapboxMatchingAPIViewModel(mapboxAPIRepository)
            }
        }
    }
}