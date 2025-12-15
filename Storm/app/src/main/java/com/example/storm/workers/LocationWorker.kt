package com.example.storm.workers

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.storm.KEY_COORDINATES
import com.example.storm.currentlocation.CurrentLocation
import com.example.storm.currentlocation.Location
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

private const val TAG = "LocationWorker"

class LocationWorker(ctx: Context, params: WorkerParameters) :
    CoroutineWorker(ctx, params) {

    override suspend fun doWork(): Result {
        Log.d(TAG, "work started")

        return withContext(Dispatchers.IO) {
            return@withContext try {
                val prevFetchedLocation: MutableList<Location> = mutableListOf()

                for (i in 1..7) {
                    val permissionGranted = ActivityCompat.checkSelfPermission(
                        applicationContext,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED

                    if (!permissionGranted) {
                        makeStatusNotification(
                            message = "To continue using the app grant it location permissions in" +
                                    " your settings",
                            applicationContext
                        )
                        Result.failure()
                    }

                    val usePreciseLocation = ActivityCompat.checkSelfPermission(
                        applicationContext,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED

                    val result = CurrentLocation.getUserLocation(
                        applicationContext,
                        usePreciseLocation
                    ).await()

                    result?.let { fetchedLocation ->
                        val location = Location(
                            latitude = fetchedLocation.latitude,
                            longitude = fetchedLocation.longitude,
                            time = System.currentTimeMillis()
                        )
                        prevFetchedLocation.add(location)
                    }
                }

                var coordinatesString = ""
                if (prevFetchedLocation.size > 1) {
                    for (location in prevFetchedLocation) {
                        coordinatesString += "${location.longitude},${location.latitude};"
                    }
                    coordinatesString = coordinatesString.removeSuffix(";")
                } else {
                    Log.e(TAG, "Failed to get accurate user location.")
                    Result.failure()
                }

                Log.d(TAG, "Got user location")

                val outputData = workDataOf(KEY_COORDINATES to coordinatesString)
                Result.success(outputData)

            } catch (throwable: Throwable) {
                Log.e(
                    TAG,
                    "LocationWorker failed",
                    throwable
                )

                Result.failure()
            }
        }
    }
}