package com.example.solweatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.solweatherapp.ui.SolWeatherScreen
import com.example.solweatherapp.ui.theme.SolWeatherAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SolWeatherAppTheme {
                SolWeatherScreen()
            }
        }
    }
}
