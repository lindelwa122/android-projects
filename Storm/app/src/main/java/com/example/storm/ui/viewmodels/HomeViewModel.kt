package com.example.storm.ui.viewmodels

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModel
import com.example.storm.currentlocation.CurrentLocation
import com.example.storm.currentlocation.weatherCodeScores
import com.example.storm.data.models.Weather
import com.example.storm.data.repositories.WeatherRepository
import com.example.storm.fakedata.OpenWeatherAPIFaker
import com.example.storm.network.OpenWeatherAPI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.count
import kotlinx.coroutines.flow.onEmpty
import kotlinx.coroutines.tasks.await

class HomeViewModel(
    private val weatherRepository: WeatherRepository
) : ViewModel() {
    /**
     * Holds current home ui state
     */
    var homeUIState by mutableStateOf(HomeUIState(
        projectedWeather = ProjectedWeather.Loading
    ))
        private set

    private suspend fun getUserLocation(context: Context): Location? {
        val permissionGranted = ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val usePreciseLocation = ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (permissionGranted) {
            return CurrentLocation.getUserLocation(
                context = context,
                usePreciseLocation = usePreciseLocation).await()
        }

        return null
    }

    private var weatherDescription = ""
    private var temperature = 0f
    private var reasons = ""

    private suspend fun getWeather(context: Context): List<com.example.storm.fakedata.Weather>? {
       val location: Location? = this.getUserLocation(context)

        location?.let { fetchedLocation ->
            val results = OpenWeatherAPIFaker.fakeIt(
                latitude = location.latitude,
                longitude = location.longitude
            )

            this.weatherDescription = results.list[0].weather[0].description
            this.temperature = results.list[0].main.temp.toFloat()

            return results.list[0].weather
        }

        return null
    }

    private suspend fun getWeatherScore(context: Context): Double? {
        val weather = this.getWeather(context)

        Log.d("VIEW MODEL", "Getting weather. Proof: $weather")

        if (weather == null) {
            homeUIState.projectedWeather = ProjectedWeather.Error("Cannot get the weather")
            return null
        }

        var score = 0.0
        val reasons = mutableListOf<String>()
        for (w in weather) {
            if (weatherCodeScores.contains(w.id.toInt())) {
                score += weatherCodeScores.getValue(w.id.toInt())
                reasons.add(w.description)
            }
       }

        this.reasons = reasons.joinToString(" and ")

        Log.d("VIEW MODEL", "I calculated the overall score here's proof: $score")

        return if (reasons.isNotEmpty()) score / reasons.size else 0.0
    }

    suspend fun getWeatherProjections(context: Context) {
        val overallScore = getWeatherScore(context)
        Log.d("VIEW MODEL", "Score: $overallScore")

        if (overallScore == null) {
            homeUIState = homeUIState.copy(
                projectedWeather = ProjectedWeather.Error("Weather score unavailable")
            )
            return
        }

        val projections: Flow<Weather?> = weatherRepository.getLatestWeather()

        projections.collect { weather ->
            Log.d("VIEW MODEL", "Weather emission: $weather")
            if (weather == null) {
                Log.d("VIEW MODEL", "Projections is empty")
                val permissionGranted = ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED

                if (permissionGranted) {
                    val location = getUserLocation(context)
                    if (location != null) {
                        // TODO: Fetch real weather data for location and insert into DB
                        // For now, using fake data from getWeatherScore
                        val weatherDetails = ProjectedWeatherDetails(
                            weatherStatus = weatherDescription.ifEmpty { reasons },
                            safetyStatus = when {
                                overallScore > 0.7 -> "Conditions extremely dangerous"
                                overallScore >= 0.4 -> "Conditions dangerous"
                                overallScore > 0.1 -> "Conditions may be dangerous"
                                else -> "You are safe"
                            },
                            safetyColor = when {
                                overallScore > 0.7 -> Color.Red
                                overallScore >= 0.4 -> Color(255, 69, 0)
                                overallScore > 0.1 -> Color.Yellow
                                else -> Color.Green
                            },
                            temperature = temperature
                        )
                        homeUIState = homeUIState.copy(
                            projectedWeather = ProjectedWeather.Success(weatherDetails)
                        )
                    } else {
                        homeUIState = homeUIState.copy(
                            projectedWeather = ProjectedWeather.Error("Location unavailable")
                        )
                    }
                } else {
                    homeUIState = homeUIState.copy(
                        projectedWeather = ProjectedWeather.Error("Location permission required")
                    )
                }
            } else {
                val weatherDetails = ProjectedWeatherDetails(
                    weatherStatus = weather.list.firstOrNull()?.weather?.firstOrNull()?.main ?: weatherDescription.ifEmpty { reasons },
                    safetyStatus = when {
                        overallScore > 0.7 -> "Conditions extremely dangerous"
                        overallScore >= 0.4 -> "Conditions dangerous"
                        overallScore > 0.1 -> "Conditions may be dangerous"
                        else -> "You are safe"
                    },
                    safetyColor = when {
                        overallScore > 0.7 -> Color.Red
                        overallScore >= 0.4 -> Color(255, 69, 0)
                        overallScore > 0.1 -> Color.Yellow
                        else -> Color.Green
                    },
                    temperature = weather.list.firstOrNull()?.main?.temp?.toFloat() ?: temperature
                )
                homeUIState = homeUIState.copy(
                    projectedWeather = ProjectedWeather.Success(weatherDetails)
                )
            }
        }
    }
}

/**
 * Represents UI State for Home
 */
data class HomeUIState(
    var projectedWeather: ProjectedWeather,
)

sealed interface ProjectedWeather {
    data class Success(val response: ProjectedWeatherDetails) : ProjectedWeather
    data class Error(val message: String) : ProjectedWeather
    object Loading : ProjectedWeather
}

data class ProjectedWeatherDetails(
    val weatherStatus: String,
    val safetyStatus: String,
    val safetyColor: Color,
    val temperature: Float,
)