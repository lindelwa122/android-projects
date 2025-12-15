package com.example.storm.serializers

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GeometryGeo(
    val type: String,
    val coordinates: List<Double>
)

@Serializable
data class RoutablePoints(
    val name: String,
    val latitude: Double,
    val longitude: Double
)

@Serializable
data class CoordinatesGeo(
    val longitude: Double,
    val latitude: Double,
    val accuracy: String,
    @SerialName("routable_points") val routablePoints: List<RoutablePoints>
)

@Serializable
data class Properties(
    @SerialName("mapbox_id") val mapboxId: String,
    @SerialName("feature_type") val featureType: String,
    @SerialName("full_address") val fullAddress: String,
    val name: String,
    @SerialName("name_preferred") val namePreferred: String,
    val coordinates: CoordinatesGeo
)

@Serializable
data class Address(
    @SerialName("mapbox_id") val mapboxId: String,
    @SerialName("address_name") val addressName: String,
    @SerialName("street_name") val streetName: String,
    val name: String
)

@Serializable
data class Street(
    @SerialName("mapbox_id") val mapboxId: String,
    val name: String
)

@Serializable
data class Alternate(
    @SerialName("mapbox_id") val mapboxId: String,
    val name: String
)

@Serializable
data class Neighborhood(
    @SerialName("mapbox_id") val mapboxId: String,
    val name: String,
    @SerialName("wikipedia_id") val wikipediaId: String,
    val alternate: Alternate
)

@Serializable
data class Locality(
    @SerialName("mapbox_id") val mapboxId: String,
    val name: String,
    @SerialName("wikipedia_id") val wikipediaId: String
)

@Serializable
data class Region(
    @SerialName("mapbox_id") val mapboxId: String,
    val name: String,
    @SerialName("wikipedia_id") val wikipediaId: String,
    @SerialName("region_code") val regionCode: String,
    @SerialName("region_code_full") val regionCodeFull: String
)

@Serializable
data class Country(
    @SerialName("mapbox_id") val mapboxId: String,
    val name: String,
    @SerialName("wikipedia_id") val wikipediaId: String,
    @SerialName("country_code") val countryCode: String,
    @SerialName("country_code_alpha_3") val countryCodeAlpha: String
)

@Serializable
data class Context(
    val address: Address,
    val street: Street,
    val neighborhood: Neighborhood,
    val postcode: Alternate,
    val locality: Locality,
    val place: Locality,
    val district: Locality,
    val region: Region,
    val country: Country,
)

@Serializable
data class FeatureGeo(
    val type: String,
    val id: String,
    val geometry: GeometryGeo,
    val properties: Properties,
    @SerialName("place_formatted") val placeFormatted: String,
    val context: Context,
)

@Serializable
data class ReverseGeocodingAPIResponse(
    val type: String,
    val features: List<FeatureGeo>,
    val attribution: String
)