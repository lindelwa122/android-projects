package com.example.storm.serializers

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PropertiesData(
    @SerialName("fill-opacity")
    val fillOpacity: Double,
    val fillColor: String,
    val opacity: Double,
    val fill: String,
    @SerialName("fillOpacity")
    val fillOpacityTwo: Double,
    val color: String,
    val contour: Int,
    val metric: String
)

@Serializable
data class Geometry(
    val coordinates: List<List<List<Double>>>,
    val type: String
)

@Serializable
data class Feature(
    val properties: PropertiesData,
    val geometry: Geometry,
    val type: String
)

@Serializable
data class MapboxIsochroneAPIResponse(
    val features: List<Feature>,
    val type: String,
)
