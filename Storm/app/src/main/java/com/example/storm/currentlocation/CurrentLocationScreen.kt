package com.example.storm.currentlocation

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresExtension
import androidx.annotation.RequiresPermission
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.storm.shared.PermissionBox
import com.example.storm.ui.viewmodels.MapboxMatchingAPIViewModel
import com.example.storm.ui.viewmodels.MapboxMatchingUIState
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.math.RoundingMode
import kotlin.collections.listOf
import kotlin.math.abs
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.storm.data.repositories.WorkManagerStormRepository
import com.example.storm.fakedata.OpenWeatherAPIFaker
import com.example.storm.network.MapboxAPI
import com.example.storm.network.OpenWeatherAPI
import com.example.storm.ui.viewmodels.MapboxIsochroneAPIViewModel
import com.example.storm.ui.viewmodels.MapboxIsochroneUIState
import com.example.storm.ui.viewmodels.OpenWeatherAPIViewModel
import com.example.storm.ui.viewmodels.OpenWeatherUIState
import com.example.storm.ui.viewmodels.StormViewModel
import kotlinx.coroutines.Job
import org.w3c.dom.Text
import retrofit2.HttpException
import java.io.IOException
import java.util.Locale
import java.util.Locale.getDefault
import kotlin.collections.mapOf
import kotlin.collections.mutableListOf

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@SuppressLint("MissingPermission")
@Composable
fun CurrentLocationScreen(stormViewModel: StormViewModel = viewModel(factory = StormViewModel.Factory)) {
    val permissions = listOf(
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.POST_NOTIFICATIONS,
    )

    PermissionBox(
        permissions = permissions,
        requiredPermissions = listOf(permissions.first()),
        onGranted = {
            CurrentLocationContent(stormViewModel::analyseRoad)
        },
    )
}

data class Location(
    val latitude: Double,
    val longitude: Double,
    val time: Long
)

data class Route(
    val location: Location,
    val overallScore: Double,
    val currentConditions: List<String>,
    val safe: Boolean
)

val weatherCodeScores = mapOf<Int, Double>(
    202 to 0.85,
    212 to 0.9,
    232 to 0.75,
    502 to 0.8,
    503 to 0.85,
    504 to 0.9,
    511 to 0.95,
    601 to 0.8,
    622 to 0.85,
    701 to 0.4,
    711 to 0.5,
    721 to 0.45,
    731 to 0.6,
    741 to 0.8,
    762 to 0.9,
    771 to 0.85,
    781 to 1.0,
)


@SuppressLint("MutableCollectionMutableState")
@RequiresPermission(
    anyOf = [
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.POST_NOTIFICATIONS],
)
@Composable
fun CurrentLocationContent(analyseRoad: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp) // Applies padding to account for the TopAppBar
    ) {
        // Add space between TopAppBar and the next element
        Spacer(modifier = Modifier.height(16.dp)) // Adjust the height as needed
        Text("You'll be notified of any dangers!")
        Button(onClick = analyseRoad) {
            Text(text = "Click Me to Start Background Process")
        }
    }
}

