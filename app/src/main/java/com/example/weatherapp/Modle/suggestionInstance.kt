package com.example.weatherapp.Modle


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor


object RetrofitInstance {
    private const val BASE_URL = "https://wft-geo-db.p.rapidapi.com/"

    private val logging = HttpLoggingInterceptor(HttpLoggingInterceptor.Logger.DEFAULT).apply {
        level = HttpLoggingInterceptor.Level.BODY
    }


    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("X-RapidAPI-Key", "b705ea1f7cmsh5597b8e52ee398ap1fe2dfjsn0bfabe595cbb")
                .addHeader("X-RapidAPI-Host", "wft-geo-db.p.rapidapi.com")
                .build()
            chain.proceed(request)
        }
        .addInterceptor(logging) // now it knows it's an Interceptor
        .build()

    val api: GeoDbApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GeoDbApi::class.java)
    }
}

