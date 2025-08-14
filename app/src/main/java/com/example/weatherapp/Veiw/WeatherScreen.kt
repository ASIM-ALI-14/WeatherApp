package com.example.weatherapp.Veiw


import android.R.attr.query
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.TextFieldDefaults
import androidx.lifecycle.viewmodel.compose.viewModel


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt

import com.example.weatherapp.R
import com.example.weatherapp.VeiwModel.CitySearchViewModel


import com.example.weatherapp.VeiwModel.Weatherviewmodel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeatherScreen() {
    val viewModel: Weatherviewmodel = viewModel()
    val weatherData by viewModel.weatherData.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    var city by remember { mutableStateOf("") }
    val apiKey = "46fc2f9c4c95d8b71935e3d0a10560c4"
    var isSearching by remember { mutableStateOf(false) }


    val context = LocalContext.current
    val current = LocalDateTime.now()
    val formatter = DateTimeFormatter.ofPattern("EEE MMMM dd | hh:mm a")
    val formatted = current.format(formatter)
    val viewModelcity: CitySearchViewModel = viewModel()
    val suggestions by viewModelcity.suggestions.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.fetchWeatherData(city, apiKey)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.horizontalGradient(
                    colors = listOf(Color("#59469d".toColorInt()), Color("#643d67".toColorInt()))
                )
            ).padding(horizontal = 30.dp).
            padding(
                WindowInsets.systemBars
                    .only(WindowInsetsSides.Top + WindowInsetsSides.Bottom)
                    .asPaddingValues()
                )

    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 12.dp)

        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AnimatedVisibility(
                    visible = isSearching,
                    enter = expandHorizontally() + fadeIn(),
                    exit = shrinkHorizontally() + fadeOut()
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextField(
                                value = city,
                                onValueChange = {
                                    city = it
                                    viewModelcity.searchCities(it)
                                },
                                leadingIcon = {
                                    Icon(
                                        Icons.Default.Search,
                                        contentDescription = null,
                                        tint = Color.White
                                    )
                                },
                                placeholder = {
                                    Text("Search city...", color = Color.White.copy(alpha = 0.6f))
                                },
                                singleLine = true,
                                shape = RoundedCornerShape(
                                    topStart = 50.dp, bottomStart = 50.dp
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .background(
                                        Color.White.copy(alpha = 0.15f),
                                        RoundedCornerShape(topStart = 50.dp, bottomStart = 50.dp)
                                    ),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    cursorColor = Color.White,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    disabledIndicatorColor = Color.Transparent
                                )
                            )

                            Button(
                                onClick = {
                                    viewModel.fetchWeatherData(city, apiKey)
                                    isSearching = false
                                },
                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFFFD700),
                                    contentColor = Color.Black
                                ),
                                shape = RoundedCornerShape(
                                    topEnd = 50.dp, bottomEnd = 50.dp
                                ),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                                modifier = Modifier.height(56.dp)
                            ) {
                                Text("OK", fontWeight = FontWeight.Bold)
                            }
                        }

                        if (suggestions.isNotEmpty()) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color("#7A4EB0".toColorInt())
                                ),
                                elevation = CardDefaults.cardElevation(6.dp)
                            ) {
                                Column {
                                    suggestions.forEachIndexed { index, suggestion ->
                                        Text(
                                            text = "${suggestion.city}, ${suggestion.country}",
                                            color = Color.White.copy(alpha = 0.9f),
                                            fontSize = 16.sp,
                                            modifier = Modifier
                                                .padding(34.dp)
                                                .fillMaxWidth()
                                                .clickable {
                                                    city = suggestion.city
                                                    viewModel.fetchWeatherData(suggestion.city, apiKey)
                                                    isSearching = false
                                                }
                                                .padding(vertical = 12.dp)
                                        )
                                        if (index < suggestions.lastIndex) {
                                            Divider(
                                                color = Color.White.copy(alpha = 0.3f),
                                                thickness = 1.dp,
                                                modifier = Modifier.padding(horizontal = 8.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Location row (visible only when search is hidden)
                AnimatedVisibility(
                    visible = !isSearching,
                    enter = expandHorizontally() + fadeIn(),
                    exit = shrinkHorizontally() + fadeOut()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color(0xFFFFD700),
                            modifier = Modifier.size(28.dp)
                        )
                        Text(
                            text = weatherData?.name ?: "Sialkot",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier.padding(start = 6.dp)
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier
                                .size(26.dp)
                                .clickable { isSearching = true }
                        )
                    }
                }
            }


            // Rest of your weather UI here...
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Text(text = weatherData?.weather?.get(0)?.description?.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
                        ?: "",
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier.fillMaxSize(),

                        textAlign = TextAlign.Center)

                    Image(
                        painter = painterResource(
                            when {
                                // Clouds
                                weatherData?.weather?.get(0)?.main?.lowercase()?.contains("cloud") == true ->
                                    R.drawable.cloudy

                                // Rain + Drizzle (both are rainy conditions)
                                weatherData?.weather?.get(0)?.main?.lowercase()?.contains("rain") == true ||
                                        weatherData?.weather?.get(0)?.main?.lowercase()?.contains("drizzle") == true ->
                                    R.drawable.rain

                                // Snow
                                weatherData?.weather?.get(0)?.main?.lowercase()?.contains("snow") == true ->
                                    R.drawable.snowy

                                // Thunderstorm
                                weatherData?.weather?.get(0)?.main?.lowercase()?.contains("thunderstorm") == true ->
                                    R.drawable.storm

                                // Atmosphere (mist, haze, fog, dust, etc.)
                                weatherData?.weather?.get(0)?.main?.lowercase()?.contains("atmosphere") == true ||
                                        weatherData?.weather?.get(0)?.description?.lowercase()?.contains("mist") == true ||
                                        weatherData?.weather?.get(0)?.description?.lowercase()?.contains("fog") == true ||
                                        weatherData?.weather?.get(0)?.description?.lowercase()?.contains("haze") == true ->
                                    R.drawable.snowy

                                // Clear
                                weatherData?.weather?.get(0)?.main?.lowercase()?.contains("clear") == true ->
                                    R.drawable.sunny

                                // Default fallback
                                else -> R.drawable.cloudy_sunny
                            }
                        ),
                        contentDescription = "Weather Icon",



                                modifier = Modifier
                            .size(150.dp)
                            .padding(top = 8.dp)
                    )
//                    DATE AND TIME
                    Text(
                        text = "${formatted}",
                        fontSize = 16.sp,
                        color = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )
//                    TEMPERATURE DETAIL
                    Text(
                        text = "${weatherData?.main?.temp}°",
                        fontSize = 63.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "H:${weatherData?.main?.temp_max?.toInt()}°     L:${weatherData?.main?.temp_min?.toInt()}°",
                        fontSize = 16.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )
//                    Box Containing the Weather Details
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding( vertical = 16.dp)
                            .background(
                                color = colorResource(id = R.color.purple),
                                shape = RoundedCornerShape(25.dp)
                            )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
//                                .height(100.dp)

                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            WeatherDetailItem(
                                icon = R.drawable.cloudy,
                                value = "${weatherData?.clouds?.all}%",
                                label = "Cloud"
                            )
                            WeatherDetailItem(
                                icon = R.drawable.wind,
                                value = "${weatherData?.wind?.speed} Km/h",
                                label = "Wind speed"
                            )
                            WeatherDetailItem(
                                icon = R.drawable.humidity,
                                value = "${weatherData?.main?.humidity} Km/h",
                                label = "Humidity"
                            )
                        }
                    }
//                    "TODAY" LABEL
                    Text(
                        text = "Today",
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding( vertical = 8.dp)
                    )
                }
                item {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(end = 20.dp)
                    ) {
                        items(items) { item ->
                            HourlyItem(item)

                        }
                    }
                }
//                WEAKLY WEATHER
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding( vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Future",
                            fontSize = 20.sp,
                            color = Color.White,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "Next 7 Days",
                            fontSize = 14.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                items(Weakitems) {
                    WeaklyItem(item = it)
                }
            }
        }

    }
}






