package com.example.storm.data.repositories

import com.example.storm.serializers.OpenWeatherAPIResponse

interface OpenWeatherAPIRepository {
    /**
     * Given a location return weather information for up to five days in cycles of 3-hours
     */
    suspend fun getWeatherData(
        latitude: String,
        longitude: String,
        language: String
    ): OpenWeatherAPIResponse
}