package com.example.storm.ui.screens.home

import android.Manifest
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.storm.ui.AppViewModelProvider
import com.example.storm.ui.theme.StormTheme
import com.example.storm.ui.viewmodels.HomeViewModel
import com.example.storm.ui.viewmodels.ProjectedWeather
import com.example.storm.ui.viewmodels.ProjectedWeatherDetails

@Composable
fun Home(
    modifier: Modifier = Modifier,
    homeViewModel: HomeViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState = homeViewModel.homeUIState
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        homeViewModel.getWeatherProjections(context)
    }

    Column (modifier=modifier) {
        when (val state = uiState.projectedWeather) {
            is ProjectedWeather.Error -> {
                Column(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = state.message,
                        color = Color.Red,
                        modifier = Modifier.padding(16.dp)
                    )
                    if (state.message.contains("permission", ignoreCase = true)) {
                    }
                }
            }
            is ProjectedWeather.Loading -> {
                Text(text = "Loading", modifier = Modifier.padding(16.dp))
            }
            is ProjectedWeather.Success -> {
                HomeBody(state.response, modifier = modifier)
            }
        }
    }
}

@Composable
fun HomeBody(
    weatherDetails: ProjectedWeatherDetails,
    modifier: Modifier = Modifier
) {
    LazyColumn (modifier) {
        item {
            Text(
                text = "STORM",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.padding(bottom = 25.dp))
        }

        item {
            Projection(
                icon = Icons.Filled.Favorite,
                weatherStatus = weatherDetails.weatherStatus,
                temperature = weatherDetails.temperature.toInt(),
                safetyStatus = weatherDetails.safetyStatus,
                safetyColor = weatherDetails.safetyColor,
                modifier = Modifier,
            )

            Spacer(modifier = Modifier.padding(bottom = 25.dp))
        }

        item {
            FrequentlyTravelledRoutes {
                Route(
                    routeName = "Home",
                    progress = 0.66f,
                )

                Route(
                    routeName = "Work",
                    progress = 0.47f,
                )

                Route(
                    routeName = "31 Dutch St",
                    progress = 0.88f,
                )
            }

            Spacer(modifier = Modifier.padding(bottom = 25.dp))
        }

        item {
            RecentAlerts {
                Alert(
                    alertTitle = "Hazardous Alert",
                    alertMessage = "Snow and thunderstorm with heavy rain reported at 122 Main Road. " +
                            "Driving conditions may be extremely dangerous."
                )

                Spacer(modifier = Modifier.padding(bottom = 10.dp))

                HorizontalDivider()

                Spacer(modifier = Modifier.padding(bottom = 5.dp))

                Alert(
                    alertTitle = "Hazardous Alert",
                    alertMessage = "Snow and thunderstorm with heavy rain reported at 122 Main Road. " +
                            "Driving conditions may be extremely dangerous."
                )

                Spacer(modifier = Modifier.padding(bottom = 10.dp))

                HorizontalDivider()

                Spacer(modifier = Modifier.padding(bottom = 5.dp))

                Alert(
                    alertTitle = "Hazardous Alert",
                    alertMessage = "Snow and thunderstorm with heavy rain reported at 122 Main Road. " +
                            "Driving conditions may be extremely dangerous."
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewHome() {
    StormTheme {
        Home(modifier = Modifier.statusBarsPadding()
            .padding(20.dp))
    }
}