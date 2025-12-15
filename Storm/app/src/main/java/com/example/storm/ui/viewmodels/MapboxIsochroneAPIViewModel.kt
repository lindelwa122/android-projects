package com.example.storm.ui.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.storm.StormApplication
import com.example.storm.data.repositories.NetworkMapboxAPIRepository
import com.example.storm.network.MapboxAPI
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.example.storm.serializers.MapboxIsochroneAPIResponse

/**
 * UI State for the Mapbox Isochrone API
 */
sealed interface MapboxIsochroneUIState {
    data class Success(val response: MapboxIsochroneAPIResponse) : MapboxIsochroneUIState
    object Error : MapboxIsochroneUIState
    object Loading : MapboxIsochroneUIState
    object NotStarted : MapboxIsochroneUIState
}

class MapboxIsochroneAPIViewModel(mapboxAPIRepository: NetworkMapboxAPIRepository) : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var mapboxIsochroneUIState: MapboxIsochroneUIState by mutableStateOf(
        MapboxIsochroneUIState.NotStarted
    )
        private set

    fun getIsochroneContours(profile: String, coordinates: String, contoursMeters: Int) {
        viewModelScope.launch {
            mapboxIsochroneUIState = MapboxIsochroneUIState.Loading
            mapboxIsochroneUIState = try {
                val result = MapboxAPI
                    .retrofitService
                    .getIsochroneContours(profile, coordinates, contoursMeters)
                MapboxIsochroneUIState.Success(result)
            } catch (e: IOException) {
                MapboxIsochroneUIState.Error
            } catch (e: HttpException) {
                MapboxIsochroneUIState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as StormApplication)
                val mapboxAPIRepository = application.container.mapboxAPIRepository
                MapboxIsochroneAPIViewModel(mapboxAPIRepository = mapboxAPIRepository)
            }
        }
    }
}