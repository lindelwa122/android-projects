package com.example.storm.data.repositories

import com.example.storm.data.dao.WeatherDao
import com.example.storm.data.models.Weather
import kotlinx.coroutines.flow.Flow

class OfflineWeatherRepository(private val weatherDao: WeatherDao) : WeatherRepository {
    override suspend fun insertWeather(weather: Weather) = weatherDao.insert(weather)

    override suspend fun deleteWeather(weather: Weather) = weatherDao.delete(weather)

    override fun getLatestWeather(): Flow<Weather?> = weatherDao.getLatestWeather()
}