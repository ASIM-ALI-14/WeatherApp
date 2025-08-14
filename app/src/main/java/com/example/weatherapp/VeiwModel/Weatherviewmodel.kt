package com.example.weatherapp.VeiwModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.Modle.WeatherApi
import com.example.weatherapp.Modle.Weatherresponce
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class Weatherviewmodel : ViewModel(){
    private val _weatherData = MutableStateFlow<Weatherresponce?>(null)
    val weatherData: StateFlow<Weatherresponce?> = _weatherData
    private val _errorMessage = MutableStateFlow<String?>(null) // ← ADD THIS
    val errorMessage: StateFlow<String?> = _errorMessage

    private val weatherApi = WeatherApi.create()
    init {
        // Load default city weather on app start
        fetchWeatherData("sialkot", "46fc2f9c4c95d8b71935e3d0a10560c4") // Replace with your real API key
    }
    fun fetchWeatherData(city: String , apiKey: String){
        val finalCity = city.ifBlank { "Sialkot" }
        viewModelScope.launch {
            try {
                val response = weatherApi.getWeather(finalCity, apiKey)
                _weatherData.value = response
                _errorMessage.value = null // clear old errors
            } catch (e: retrofit2.HttpException) {
                if (e.code() == 404) {
                    _errorMessage.value = "Invalid city name"
                } else {
                    _errorMessage.value = "Something went wrong"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Unable to fetch data"
            }

        }
    }

}