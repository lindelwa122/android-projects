package com.example.storm.network

import com.example.storm.BuildConfig
import com.example.storm.serializers.OpenWeatherAPIResponse
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

private const val BASE_URL = "https://open-weather13.p.rapidapi.com/"

private const val RAPIDAPI_API_KEY: String = BuildConfig.RAPIDAPI_API_KEY

private val logging = HttpLoggingInterceptor().apply {
    setLevel(HttpLoggingInterceptor.Level.BODY)
}

private val client = OkHttpClient.Builder()
    .addInterceptor(logging)
    .build()

private val retrofit = Retrofit.Builder()
    .addConverterFactory(
        Json.asConverterFactory("application/json".toMediaType())
    )
    .baseUrl(BASE_URL)
    .client(client)
    .build()

interface OpenWeatherAPIService {
    @Headers(
        "x-rapidapi-key: $RAPIDAPI_API_KEY",
        "x-rapidapi-host: open-weather13.p.rapidapi.com"
    )
    @GET("fivedaysforcast")
    suspend fun getWeatherData(
        @Query("latitude") latitude: String,
        @Query("longitude") longitude: String,
        @Query("lang") language: String
    ): OpenWeatherAPIResponse
}

object OpenWeatherAPI {
    val retrofitService : OpenWeatherAPIService by lazy {
        retrofit.create(OpenWeatherAPIService::class.java)
    }
}
