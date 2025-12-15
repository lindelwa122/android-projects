package com.example.storm.data.repositories

import com.example.storm.network.OpenWeatherAPIService
import com.example.storm.serializers.OpenWeatherAPIResponse

class NetworkOpenWeatherAPIRepository(
    private val openWeatherAPIService: OpenWeatherAPIService
) : OpenWeatherAPIRepository {
    override suspend fun getWeatherData(
        latitude: String,
        longitude: String,
        language: String
    ): OpenWeatherAPIResponse =
        openWeatherAPIService.getWeatherData(latitude, longitude, language)
}