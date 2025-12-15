package com.example.storm.data

import android.content.Context
import com.example.storm.data.database.StormDatabase
import com.example.storm.data.repositories.NetworkMapboxAPIRepository
import com.example.storm.data.repositories.NetworkOpenWeatherAPIRepository
import com.example.storm.data.repositories.OfflineWeatherRepository
import com.example.storm.data.repositories.WeatherRepository
import com.example.storm.data.repositories.WorkManagerStormRepository
import com.example.storm.network.MapboxAPIService
import com.example.storm.network.OpenWeatherAPIService
import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType

/**
 * Dependency Injection container at the application level.
 */
interface AppContainer {
    /**
     * DI implementation for Mapbox API repository
     */
    val mapboxAPIRepository : NetworkMapboxAPIRepository

    /**
     * DI implementation for OpenWeather API repository
     */
    val openWeatherAPIRepository : NetworkOpenWeatherAPIRepository

    /**
     * Implementation for WorkManagerStormRepository
     */
    val workManagerStormRepository: WorkManagerStormRepository

    val weatherRepository: WeatherRepository
}

/**
 * Implementation for the Dependency Injection container at the application level.
 *
 * Variables are initialized lazily and the same instance is shared across the whole app.
 */
class DefaultAppContainer(context: Context) : AppContainer {
    private val baseUrlForMapbox = "https://api.mapbox.com/"

    /**
     * Use the Retrofit builder to build a retrofit object using a kotlinx.serialization converter
     */
    private val retrofitForMapbox: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrlForMapbox)
        .build()

    /**
     * Retrofit service object for creating api calls
     */
    private val retrofitServiceForMapboxAPI: MapboxAPIService by lazy {
        retrofitForMapbox.create(MapboxAPIService::class.java)
    }

    override val mapboxAPIRepository: NetworkMapboxAPIRepository by lazy {
        NetworkMapboxAPIRepository(retrofitServiceForMapboxAPI)
    }

    private val baseUrlForOpenWeather = "https://open-weather13.p.rapidapi.com"

    private val retrofitForOpenWeather: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrlForOpenWeather)
        .build()

    private val retrofitServiceForOpenWeatherAPI: OpenWeatherAPIService by lazy {
        retrofitForOpenWeather.create(OpenWeatherAPIService::class.java)
    }

    override val openWeatherAPIRepository: NetworkOpenWeatherAPIRepository by lazy {
        NetworkOpenWeatherAPIRepository(retrofitServiceForOpenWeatherAPI)
    }

    override val workManagerStormRepository = WorkManagerStormRepository(context)

    /**
     * Implementation for [WeatherRepository]
     */
    override val weatherRepository: WeatherRepository by lazy {
        OfflineWeatherRepository(StormDatabase.getDatabase(context).weatherDao())
    }
}