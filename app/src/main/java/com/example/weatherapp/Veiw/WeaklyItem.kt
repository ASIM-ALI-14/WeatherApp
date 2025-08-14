package com.example.weatherapp.Veiw

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.Modle.WeaklyModel
import com.example.weatherapp.R

@Composable
fun WeaklyItem(item: WeaklyModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding( vertical = 4.dp)
        ,verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = item.day,
            color = Color.White,
            fontSize = 14.sp
        )
        Image(
            painter = painterResource(
                id = when (item.picPath) {
                    "cloudy_sunny" -> R.drawable.cloudy_sunny
                    "cloudy" -> R.drawable.cloudy
                    "windy" -> R.drawable.windy
                    "sunny" -> R.drawable.sunny
                    "wind" -> R.drawable.wind
                    "rainy" -> R.drawable.rainy
                    else -> R.drawable.sunny

                }
            ),
            contentDescription = null,
            modifier = Modifier
                .padding(start = 32.dp)
                .size(49.dp)
        )
        Text(
            text = item.status,
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp),
            color = Color.White,
            fontSize = 14.sp
        )
        Text(
            text = "${item.highTemp}°",
            modifier = Modifier.padding(end = 16.dp),
            color = Color.White,
            fontSize = 14.sp
        )
        Text(
            text = "${item.lowTemp}°",

            color = Color.White,
            fontSize = 14.sp
        )
    }

}

val Weakitems = listOf(
    WeaklyModel("Mon", "sunny", "sunny", 25, 18),
    WeaklyModel("Tue", "wind", "wind", 26, 19),
    WeaklyModel("Wed", "rainy", "rainy", 27, 20),
    WeaklyModel("Thu", "cloudy", "cloudy", 28, 21),
    WeaklyModel("Fri", "sunny", "sunny", 29, 22),


    )