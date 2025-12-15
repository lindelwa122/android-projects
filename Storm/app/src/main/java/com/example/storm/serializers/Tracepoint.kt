package com.example.storm.serializers

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SpeedTracepoint(
    val speed: Int = 0,
    val unit: String = "km/h"
)

@Serializable
data class Tracepoint(
    @SerialName("matchings_index") val matchingsIndex: Int,
    @SerialName("waypoint_index") val waypointIndex: Int,
    @SerialName("alternatives_count") val alternativesCount: Int,
    val distance: Double, // Changed to Double to match JSON
    val name: String,
    val location: List<Double>, // Changed to List<Double> to match JSON
    @SerialName("maxspeed") val maxSpeed: SpeedTracepoint? = null // Made optional
)

@Serializable
data class Admin(
    @SerialName("iso_3166_1_alpha3") val iso3166_1Alpha3: String,
    @SerialName("iso_3166_1") val iso3166_1: String
)

@Serializable
data class Leg(
    @SerialName("via_waypoints") val viaWaypoints: List<String> = emptyList(),
    val admins: List<Admin>,
    val weight: Double,
    val duration: Double,
    val steps: List<String> = emptyList(),
    val distance: Double,
    val summary: String
)

@Serializable
data class Matching(
    val confidence: Double,
    @SerialName("weight_name") val weightName: String,
    val weight: Double,
    val duration: Double,
    val distance: Double,
    val legs: List<Leg>,
    val geometry: String
)

@Serializable
data class MapboxMatchingAPIResponse(
    val matchings: List<Matching>,
    val tracepoints: List<Tracepoint?>, // Allow null elements in the list
    val code: String,
    val uuid: String
)