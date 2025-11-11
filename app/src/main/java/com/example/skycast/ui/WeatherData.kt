package com.example.skycast

data class WeatherData(
    val name: String,
    val main: Main,
    val weather: List<Weather>,
    val wind: Wind
)

data class Main(
    val temp: Float,
    val humidity: Int,
    val temp_min: Float,
    val temp_max: Float
)

data class Weather(
    val main: String,
    val description: String
)

data class Wind(
    val speed: Float
)
