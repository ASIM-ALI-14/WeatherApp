package com.example.weatherapp.Modle

import retrofit2.http.GET
import retrofit2.http.Query

interface GeoDbApi {
    @GET("v1/geo/cities")
    suspend fun getCities(
        @Query("namePrefix") prefix: String,
        @Query("limit") limit: Int = 3
    ): GeoDbResponse
}

data class GeoDbResponse(val data: List<CityData>)
data class CityData(val city: String, val country: String)
