package com.example.weatherapp

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween

import com.example.weatherapp.Veiw.WeatherScreen
import com.example.weatherapp.View.SplashScreen
import com.google.accompanist.navigation.animation.rememberAnimatedNavController
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable

@OptIn(ExperimentalAnimationApi::class)
class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberAnimatedNavController()

            AnimatedNavHost(
                navController = navController,
                startDestination = "splash",
                enterTransition = { fadeIn(animationSpec = tween(1000)) },
                exitTransition = { fadeOut(animationSpec = tween(1000)) }
            ) {
                composable("splash") {
                    SplashScreen(
                        onGetStarted = {
                            navController.navigate("weather") {
                                popUpTo("splash") { inclusive = true }
                            }
                        }
                    )
                }
                composable("weather") {
                    WeatherScreen()
                }
            }
        }
    }
}

