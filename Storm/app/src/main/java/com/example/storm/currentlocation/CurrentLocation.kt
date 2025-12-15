package com.example.storm.currentlocation

import android.Manifest
import android.content.Context
import android.location.Location
import androidx.annotation.RequiresPermission
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.gms.tasks.Task

class CurrentLocation {
    companion object {
        @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
        fun getUserLocation(context: Context, usePreciseLocation: Boolean): Task<Location?> {
            val locationClient =
                LocationServices.getFusedLocationProviderClient(context)

            val priority = if (usePreciseLocation) {
                Priority.PRIORITY_HIGH_ACCURACY
            } else {
                Priority.PRIORITY_BALANCED_POWER_ACCURACY
            }

            val result = locationClient.getCurrentLocation(
                priority,
                CancellationTokenSource().token,
            )

            return result
        }
    }
}