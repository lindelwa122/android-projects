package com.example.storm.data.repositories

import com.example.storm.network.MapboxAPIService
import com.example.storm.serializers.MapboxIsochroneAPIResponse
import com.example.storm.serializers.MapboxMatchingAPIResponse
import com.example.storm.serializers.ReverseGeocodingAPIResponse

class NetworkMapboxAPIRepository(
    private val mapboxAPIService: MapboxAPIService
) : MapboxAPIRepository {
    override suspend fun getIsochroneContours(
        profile: String,
        coordinates: String,
        contoursMeters: Int
    ): MapboxIsochroneAPIResponse =
        mapboxAPIService.getIsochroneContours(
            profile, coordinates, contoursMeters
        )

    override suspend fun getPathNetworkOnTheRoad(
        profile: String,
        coordinates: String
    ): MapboxMatchingAPIResponse =
        mapboxAPIService.getPathNetworkOnTheRoadClosestToTheInputTraces(
        profile = profile, coordinates = coordinates
    )

    override suspend fun getAddress(
        longitude: Double,
        latitude: Double
    ): ReverseGeocodingAPIResponse =
        mapboxAPIService.getAddress(longitude, latitude)
}