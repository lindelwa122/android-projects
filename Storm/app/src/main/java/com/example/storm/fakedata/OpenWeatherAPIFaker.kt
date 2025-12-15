package com.example.storm.fakedata

import android.os.Message
import kotlinx.coroutines.delay
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.math.floor

data class Coord(
    val lat: Double,
    val lon: Double
)

data class City(
    val id: Long = 0,
    val name: String = "Johannesburg",
    val coord: Coord,
    val country: String = "ZA",
    val population: Int = 0,
    val timezone: Int = 2,
    val sunrise: Long = 0L,
    val sunset: Long = 0L,
)

data class Weather(
    val id: Long,
    val main: String,
    val description: String,
    val icon: String
)

data class WeatherDataPoint(
    val dt: Long,
    val main: Main,
    val weather: List<Weather>,
    val clouds: Cloud,
    val wind: Wind,
    val visibility: Int,
    val pop: Int,
    val sys: Sys,
    val dtTxt: String,
)

data class Main(
    val temp: Double,
    val feelsLike: Double,
    val tempMin: Double,
    val tempMax: Double,
    val pressure: Int,
    val seaLevel: Int,
    val groundLevel: Int,
    val humidity: Int,
    val tempKf: Double
)

data class Cloud(
    val all: Int
)

data class Wind(
    val speed: Double,
    val deg: Int,
    val gust: Double
)

data class Sys(
    val pod: String
)

data class Response(
    val cod: String = "",
    val message: Int = 0,
    val cnt: Int = 0,
    val list: List<WeatherDataPoint>,
    val city: City
)

val weatherCodes = mapOf<Int, String>(
    200 to "thunderstorm with light rain",
    201 to "thunderstorm with rain",
    202 to "thunderstorm with heavy rain",
    210 to "light thunderstorm",
    211 to "thunderstorm",
    212 to "heavy thunderstorm",
    221 to "ragged thunderstorm",
    230 to "thunderstorm with light drizzle",
    231 to "thunderstorm with drizzle",
    232 to "thunderstorm with heavy drizzle",
    300 to "light intensity drizzle",
    301 to "drizzle",
    302 to "heavy intensity drizzle",
    310 to "light intensity drizzle",
    311 to "drizzle light",
    312 to "heavy intensity drizzle rain",
    313 to "shower rain and drizzle",
    314 to "heavy shower rain and drizzle",
    321 to "shower drizzle",
    500 to "light rain",
    501 to "moderate rain",
    502 to "heavy intensity rain",
    503 to "vry heavy rain",
    504 to "extreme rain",
    511 to "freezing rain",
    521 to "shower rain",
    522 to "heavy intensity shower rain",
    531 to "ragged shower rain",
    600 to "light snow",
    601 to "snow",
    602 to "heavy snow",
    611 to "sleet",
    612 to "light shower sleet",
    613 to "shower sleet",
    615 to "light rain and snow",
    616 to "rain and snow",
    620 to "shower rain",
    621 to "shower snow",
    622 to "heavy shower snow",
    701 to "mist",
    711 to "smoke",
    721 to "haze",
    731 to "sand/dust whirls",
    741 to "fog",
    751 to "sand",
    761 to "dust",
    762 to "ash",
    771 to "squalls",
    781 to "tornado",
    800 to "clear sky",
    801 to "few clouds",
    802 to "scattered clouds",
    803 to "broken clouds",
    804 to "overcast clouds",
)

class OpenWeatherAPIFaker {
    companion object {
        suspend fun fakeIt(latitude: Double, longitude: Double): Response {
            // simulate async response
            delay(floor(Math.random() * 1000).toLong())

            return Response(
                list = listOf(fakeWeatherDataPoint()),
                city = City(coord = Coord(latitude, longitude))
            )
        }

        private fun fakeWeatherDataPoint(): WeatherDataPoint {
            val dt = System.currentTimeMillis()
            val visibility = floor(Math.random() * 10000).toInt()
            val pop = (floor(Math.random() * 1_000_000_000L) + 100000).toInt()

            return WeatherDataPoint(
                dt = dt,
                main = this.fakeMain(),
                weather = this.fakeWeather(),
                clouds = this.fakeCloud(),
                wind = this.fakeWind(),
                visibility = visibility,
                pop = pop,
                sys = fakeSys(),
                dtTxt = ""
            )
        }

        private fun fakeMain(): Main {
            // highest: 134, lowest: 14
            val temp = (Math.random() * 120) + 14
            val feelsLike = temp + (Math.random() * 8).minus(4)
            val tempMin = temp - 10
            val tempMax = temp + 10
            val pressure = 1019
            val seaLevel = 0
            val groundLevel = 0
            val humidity: Int = floor(Math.random() * 100).toInt()
            val tempKf = 0.0

            return Main(
                temp,
                feelsLike,
                tempMin,
                tempMax,
                pressure,
                seaLevel,
                groundLevel,
                humidity,
                tempKf
            )
        }

        private fun fakeCloud(): Cloud {
            return Cloud(floor(Math.random() * 100).toInt())
        }

        private fun fakeWind(): Wind {
            val speed = floor(Math.random() * 25)
            val gust = floor(Math.random() * 30)
            val deg = floor(Math.random() * 360.plus(1)).toInt()

            return Wind(speed, deg, gust)
        }

        private fun fakeSys(): Sys {
            return Sys("")
        }

        private fun fakeWeather(): List<Weather> {
            val n = floor(Math.random() * 3).plus(1).toInt()
            val weather = mutableListOf<Weather>()

            for (i in 1..n) {
                val w = weatherCodes.keys.toList().random()
                weather.add(Weather(
                    id = w.toLong(),
                    main = weatherCodes.getValue(w),
                    description = weatherCodes.getValue(w),
                    icon = "")
                )
            }

            return weather
        }
    }
}