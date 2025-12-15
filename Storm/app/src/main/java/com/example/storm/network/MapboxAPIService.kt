package com.example.storm.network

import com.example.storm.BuildConfig
import com.example.storm.serializers.MapboxIsochroneAPIResponse
import com.example.storm.serializers.MapboxMatchingAPIResponse
import com.example.storm.serializers.ReverseGeocodingAPIResponse
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import kotlin.math.log

private const val BASE_URL = "https://api.mapbox.com/"

private const val MAPBOX_API_KEY: String = BuildConfig.MAPBOX_API_KEY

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

interface MapboxAPIService {
    @GET(
        "matching/v5/mapbox/{profile}/{coordinates}.json?" +
                "radiuses=50;50;50;50;50;50;50&access_token=$MAPBOX_API_KEY"
    )
    suspend fun getPathNetworkOnTheRoadClosestToTheInputTraces(
        @Path("profile") profile: String,
        @Path("coordinates") coordinates: String
    ): MapboxMatchingAPIResponse

    @GET("isochrone/v1/mapbox/{profile}/{coordinates}?" +
            "denoise=1.0&polygons=true&access_token=$MAPBOX_API_KEY")
    suspend fun getIsochroneContours(
        @Path("profile") profile: String,
        @Path("coordinates") coordinates: String,
        @Query("contours_meters") contoursMeters: Int
    ): MapboxIsochroneAPIResponse

    @GET("search/geocode/v6/reverse?types=address&access_token=$MAPBOX_API_KEY")
    suspend fun getAddress(
        @Query("longitude") longitude: Double,
        @Query("latitude") latitude: Double
    ): ReverseGeocodingAPIResponse
}

object MapboxAPI {
    val retrofitService : MapboxAPIService by lazy {
        retrofit.create(MapboxAPIService::class.java)
    }
}