package com.example.storm.workers

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.ActivityCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.storm.KEY_COORDINATES
import com.example.storm.currentlocation.Location
import com.example.storm.currentlocation.Route
import com.example.storm.currentlocation.weatherCodeScores
import com.example.storm.fakedata.OpenWeatherAPIFaker
import com.example.storm.network.MapboxAPI
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

private const val TAG = "RouteAnalysisWorker"

class RouteAnalysisWorker(ctx: Context, params: WorkerParameters) :
    CoroutineWorker(ctx, params) {

    private suspend fun getAddress(location: Location): String {
        val response = MapboxAPI.retrofitService.getAddress(
            longitude = location.longitude,
            latitude = location.latitude
        )
        return if (response.features.isEmpty()) "Unknown"
        else response.features[0].context.address.name
    }

    private suspend fun createAlert (
        analysedRoutes: MutableList<Route>,
        dangerLevel: Int,
        predicate: (Route) -> Boolean): List<String> {

        val hazardousRoutes = analysedRoutes.filter { route -> predicate(route) }

        var reasons = hazardousRoutes[0].currentConditions[0]
        var places = getAddress(hazardousRoutes[0].location)

        if (hazardousRoutes.size >= 2) {
            reasons += " and ${hazardousRoutes[1].currentConditions[0]}"
            places += " and ${getAddress(hazardousRoutes[1].location)}"
        }

        return when (dangerLevel) {
            1 -> listOf(
                "MILDLY DANGEROUS ALERT",
                "$reasons reported at $places. " +
                    "Driving conditions maybe dangerous. Open your app for " +
                    "safer routes."
            )

            2 -> listOf(
                "UNSAFE ALERT",
                "$reasons reported at $places. " +
                    "Driving conditions are dangerous. Open your app for " +
                    "safer routes or avoid travel."
                )

            3 -> listOf(
                "HAZARDOUS ALERT",
                "$reasons reported at $places. " +
                        "Driving conditions are extremely dangerous. Open your app for " +
                        "safer routes or avoid travel immediately."
                )

            else -> listOf("", "")
        }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override suspend fun doWork(): Result {
        Log.d(TAG, "Started route analysis work")

        val coordinates = inputData.getString(KEY_COORDINATES)

        return withContext(Dispatchers.IO) {
            return@withContext try {
                require(!coordinates.isNullOrBlank()) {
                    val errorMessage =
                        "KEY COORDINATES NOT FOUND. PROCESS CHARGED WITH GETTING LOCATION FAILED"

                    Log.e(TAG, errorMessage)
                    errorMessage
                }

                val response = MapboxAPI.retrofitService.getIsochroneContours(
                    profile = "driving",
                    coordinates = coordinates,
                    contoursMeters = 15000
                )

                Log.d(TAG, "Successfully retrieved location")

                val viablePossibleLocations = mutableListOf<Location>()

                val locations: List<List<Double>> = response.features[0].geometry.coordinates[0]

                for (location in locations) {
                    val lon: Double = location[0]
                    val lat: Double = location[1]

                    viablePossibleLocations.add(Location(
                        latitude = lat,
                        longitude = lon,
                        time = System.currentTimeMillis())
                    )
                }

                Log.d(TAG, "We have all viable possible locations. Look ${viablePossibleLocations.size}")

                val analysedRoutes = mutableListOf<Route>()

                for (location in viablePossibleLocations.slice(1..10)) {
                    try {
                        val results = OpenWeatherAPIFaker.fakeIt(
                            latitude = location.latitude,
                            longitude = location.longitude
                        )

                        val weather = results.list[0].weather

                        var score = 0.0
                        val reasons = mutableListOf<String>()
                        for (w in weather) {
                            if (weatherCodeScores.contains(w.id.toInt())) {
                                score += weatherCodeScores.getValue(w.id.toInt())
                                reasons.add(w.description)
                            }
                        }

                        val overallScore: Double =
                            if (reasons.isNotEmpty()) score / reasons.size else 0.0

                        val route = Route(
                            location = location,
                            overallScore = overallScore,
                            currentConditions = reasons,
                            safe = score < 0.4,
                        )

                        Log.d(TAG, "Route: $route")

                        analysedRoutes.add(route)

                    } catch (e: IOException) {
                        Log.e("While getting location", e.stackTraceToString())
                    } catch (e: HttpException) {
                        Log.e("While getting location", e.stackTraceToString())
                    }
                }

                Log.d(TAG, "Yay! We have analysed all routes")

                val alertInfo: List<String> = if (analysedRoutes.any { it.overallScore > 0.7 }) {
                    createAlert(analysedRoutes, 3) {
                        it.overallScore > 0.7
                    }
                }

                else if (analysedRoutes.any { it.overallScore >= 0.4 }) {
                    createAlert(analysedRoutes, 2) {
                        it.overallScore >= 0.4 && it.overallScore <= 7
                    }
                }

                else if (analysedRoutes.any { it.overallScore > 0.1 }) {
                    createAlert(analysedRoutes, 1) {
                        it.overallScore > 0.1 && it.overallScore < 0.3
                    }
                }

                else {
                    listOf("", "")
                }

                val alertTitle = alertInfo[0]
                val alertMessage = alertInfo[1]

                if (alertMessage.isNotEmpty()) {
                    Log.d(TAG, "message: $alertMessage")
                    val permissionGranted = ActivityCompat.checkSelfPermission(
                        applicationContext,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED

                    if (permissionGranted) {
                        makeStatusNotification(alertMessage, applicationContext, alertTitle)
                    } else {
                        Log.e(TAG, "Notification permission denied")
                    }
                } else {
                    Log.d(TAG, "The message is empty")
                }

                Result.success()
            } catch (throwable: Throwable) {
                Log.e(
                    TAG,
                    "Route Analysis Worker failed.",
                    throwable
                )

                Result.failure()
            }
        }
    }
}