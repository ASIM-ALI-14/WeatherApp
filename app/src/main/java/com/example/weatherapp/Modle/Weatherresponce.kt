package com.example.weatherapp.Modle

data class Weatherresponce (
    val name : String,
    val weather: List<Weather>,
    val main: main,
    val clouds: clouds,
    val wind: wind
)
data class main(
    val temp: Float,
    val humidity: Int,
    val temp_min: Float,
    val temp_max: Float
)
data class Weather(
    val description: String,
    val main: String,
)
data class clouds(
    val all : String
)
data class wind(
    val speed: Float
)