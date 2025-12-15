package com.example.storm.data.repositories

import com.example.storm.data.models.Weather
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    /**
     * Insert weather in the data source
     */
    suspend fun insertWeather(weather: Weather)

    /**
     * Delete weather from the data source
     */
    suspend fun deleteWeather(weather: Weather)

    /**
     * Retrieve the latest stored weather data
     */
    fun getLatestWeather(): Flow<Weather?>
}