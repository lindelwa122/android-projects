package com.example.storm.data.models

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

// TypeConverters for lists
class Converters {
    @TypeConverter
    fun fromWeatherDataPointList(list: List<WeatherDataPoint>?): String? {
        return list?.let { Gson().toJson(it) }
    }

    @TypeConverter
    fun toWeatherDataPointList(json: String?): List<WeatherDataPoint>? {
        return json?.let {
            Gson().fromJson(it, object : com.google.gson.reflect.TypeToken<List<WeatherDataPoint>>() {}.type)
        }
    }

    @TypeConverter
    fun fromWeatherDataList(list: List<WeatherData>?): String? {
        return list?.let { Gson().toJson(it) }
    }

    @TypeConverter
    fun toWeatherDataList(json: String?): List<WeatherData>? {
        return json?.let {
            Gson().fromJson(it, object : com.google.gson.reflect.TypeToken<List<WeatherData>>() {}.type)
        }
    }
}

// Coord: Flattens to location_lat, location_lon
data class Coord(
    @ColumnInfo(name = "lat")
    val lat: Double,
    @ColumnInfo(name = "lon")
    val lon: Double
)

// City: Flattens with explicit column names to avoid conflicts
data class City(
    @ColumnInfo(name = "city_id")
    val id: Long,
    @ColumnInfo(name = "city_name")
    val name: String,
    @Embedded(prefix = "city_coord_")
    val coord: Coord, // Becomes city_coord_lat, city_coord_lon
    @ColumnInfo(name = "city_country")
    val country: String,
    @ColumnInfo(name = "city_population")
    val population: Int,
    @ColumnInfo(name = "city_timezone")
    val timezone: Int,
    @ColumnInfo(name = "city_sunrise")
    val sunrise: Long,
    @ColumnInfo(name = "city_sunset")
    val sunset: Long
)

// WeatherData: Stored as JSON in WeatherDataPoint
data class WeatherData(
    @ColumnInfo(name = "weather_id")
    val id: Long,
    @ColumnInfo(name = "weather_main")
    val main: String,
    @ColumnInfo(name = "weather_description")
    val description: String,
    @ColumnInfo(name = "weather_icon")
    val icon: String
)

// Main: Flattens with explicit column names
data class Main(
    @ColumnInfo(name = "main_temp")
    val temp: Double,
    @ColumnInfo(name = "main_feels_like")
    val feelsLike: Double,
    @ColumnInfo(name = "main_temp_min")
    val tempMin: Double,
    @ColumnInfo(name = "main_temp_max")
    val tempMax: Double,
    @ColumnInfo(name = "main_pressure")
    val pressure: Int,
    @ColumnInfo(name = "main_sea_level")
    val seaLevel: Int,
    @ColumnInfo(name = "main_ground_level")
    val groundLevel: Int,
    @ColumnInfo(name = "main_humidity")
    val humidity: Int,
    @ColumnInfo(name = "main_temp_kf")
    val tempKf: Double
)

// Cloud: Flattens to clouds_all
data class Cloud(
    @ColumnInfo(name = "clouds_all")
    val all: Int
)

// Wind: Flattens with explicit column names
data class Wind(
    @ColumnInfo(name = "wind_speed")
    val speed: Double,
    @ColumnInfo(name = "wind_deg")
    val deg: Int,
    @ColumnInfo(name = "wind_gust")
    val gust: Double
)

// Sys: Flattens to sys_pod
data class Sys(
    @ColumnInfo(name = "sys_pod")
    val pod: String
)

// WeatherDataPoint: Nested objects flattened, weather list as JSON
data class WeatherDataPoint(
    @ColumnInfo(name = "dt")
    val dt: Long,
    @Embedded
    val main: Main,
    @TypeConverters(Converters::class)
    @ColumnInfo(name = "weather")
    val weather: List<WeatherData>,
    @Embedded
    val clouds: Cloud,
    @Embedded
    val wind: Wind,
    @ColumnInfo(name = "visibility")
    val visibility: Int,
    @ColumnInfo(name = "pop")
    val pop: Int,
    @Embedded
    val sys: Sys,
    @ColumnInfo(name = "dt_txt")
    val dtTxt: String
)

// Weather: Main entity, flattened with TypeConverters for lists
@Entity(
    tableName = "weather",
    indices = [Index(value = ["recorded_at"])]
)
@TypeConverters(Converters::class)
data class Weather(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int,
    @ColumnInfo(name = "cod")
    val cod: String,
    @ColumnInfo(name = "message")
    val message: Int,
    @ColumnInfo(name = "cnt")
    val cnt: Int,
    @ColumnInfo(name = "list")
    val list: List<WeatherDataPoint>, // Stored as JSON
    @Embedded
    val city: City,
    @ColumnInfo(name = "recorded_at")
    val recordedAt: Long,
    @Embedded(prefix = "location_")
    val location: Coord // Becomes location_lat, location_lon
)