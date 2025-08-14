package com.example.weatherapp.VeiwModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.Modle.CityData
import com.example.weatherapp.Modle.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CitySearchViewModel : ViewModel() {
    private val _suggestions = MutableStateFlow<List<CityData>>(emptyList())
    val suggestions: StateFlow<List<CityData>> = _suggestions

    fun searchCities(query: String) {
        if (query.length < 2) {
            _suggestions.value = emptyList()
            return
        }
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getCities(query)
                println("DEBUG: API returned ${response.data.size} cities")
                response.data.forEach {
                    println("DEBUG: ${it.city}, ${it.country}")
                }
                _suggestions.value = response.data
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
