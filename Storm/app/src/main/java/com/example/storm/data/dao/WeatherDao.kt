package com.example.storm.data.dao

import com.example.storm.data.models.Weather
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(weather: Weather)

    @Delete
    suspend fun delete(weather: Weather)

    @Query("SELECT * FROM weather ORDER BY recorded_at DESC LIMIT 1")
    fun getLatestWeather(): Flow<Weather?>
}