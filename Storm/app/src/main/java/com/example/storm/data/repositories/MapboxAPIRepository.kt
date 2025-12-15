package com.example.storm.data.repositories

import com.example.storm.serializers.Geometry
import com.example.storm.serializers.MapboxIsochroneAPIResponse
import com.example.storm.serializers.MapboxMatchingAPIResponse
import com.example.storm.serializers.ReverseGeocodingAPIResponse
import com.example.storm.serializers.Tracepoint

interface MapboxAPIRepository {
    /**
     * Given a location and a routing profile, retrieve up to four isochrone contours.
     * The contours are calculated using rasters and are returned as either polygon or line features
     */

    suspend fun getIsochroneContours(
        profile: String,
        coordinates: String,
        contoursMeters: Int
    ): MapboxIsochroneAPIResponse

    /**
     * The Mapbox Map Matching API snaps fuzzy, inaccurate traces from a GPS unit or a phone to the
     * road and path network using the Directions API. This produces clean paths that can be
     * displayed on a map or used for other analysis
     */
    suspend fun getPathNetworkOnTheRoad(
        profile: String,
        coordinates: String
    ): MapboxMatchingAPIResponse

    /**
     * Reverse geocoding turns geographic coordinates into place names, turning -77.050, 38.889
     * into 2 Lincoln Memorial Circle SW. These location names can vary in specificity, from
     * individual addresses to states and countries that contain the given coordinates.
     */
    suspend fun getAddress(
        longitude: Double,
        latitude: Double
    ): ReverseGeocodingAPIResponse
}