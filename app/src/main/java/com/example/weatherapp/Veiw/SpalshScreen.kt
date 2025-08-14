package com.example.weatherapp.View

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.navigation.NavController
import com.example.weatherapp.Modle.Routes
import com.example.weatherapp.R
import kotlinx.coroutines.delay
@Composable
fun SplashScreen(onGetStarted: () -> Unit) {
    var alpha by remember { mutableStateOf(0f) }

    // Fade-in animation when splash screen shows
    LaunchedEffect(Unit) {
        alpha = 1f
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color("#643d67".toColorInt()),
                        Color("#59469d".toColorInt())
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .alpha(animateFloatAsState(alpha, tween(1000)).value)
        ) {
            Spacer(modifier = Modifier.height(120.dp))
            Image(
                painter = painterResource(R.drawable.mian),
                contentDescription = null,
                modifier = Modifier.size(230.dp)
            )
            Spacer(modifier = Modifier.height(200.dp))
            Text(
                text = "Weather",
                fontSize = 45.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
            Text(
                text = "Forecast",
                fontSize = 55.sp,
                color = Color(0xFFFFE600)
            )
            Spacer(modifier = Modifier.height(7.dp))
            Text(
                text = "Check real-time forecasts with style.",
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 35.dp),
                color = Color.LightGray
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onGetStarted,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 94.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFECCC28),
                    contentColor = Color(0xFF0E4627)
                )
            ) {
                Text(text = "Get Started")
            }
        }
    }
}

