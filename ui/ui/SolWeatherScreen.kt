package com.example.solweatherapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.solweatherapp.ui.components.CurrentWeatherDisplay
import com.example.solweatherapp.ui.components.EmergencyWeatherAlertCard
import com.example.solweatherapp.ui.components.HourlyForecastCard
import com.example.solweatherapp.ui.components.LocationListHeader
import com.example.solweatherapp.ui.components.LocationTitleHeader
import com.example.solweatherapp.ui.components.TenDayOutlookCard
import com.example.solweatherapp.ui.model.CurrentWeather
import com.example.solweatherapp.ui.model.DailyForecast
import com.example.solweatherapp.ui.model.HourlyForecast
import com.example.solweatherapp.ui.model.LocationItem
import com.example.solweatherapp.ui.model.MockWeatherData
import com.example.solweatherapp.ui.theme.OuterPurpleBackgroundBottom
import com.example.solweatherapp.ui.theme.OuterPurpleBackgroundTop
import com.example.solweatherapp.ui.theme.PhoneFrameBackground
import com.example.solweatherapp.ui.theme.PhoneFrameBorder
import com.example.solweatherapp.ui.theme.SolWeatherAppTheme

@Composable
fun SolWeatherScreen(
    modifier: Modifier = Modifier,
    locations: List<LocationItem> = MockWeatherData.locations,
    currentWeather: CurrentWeather = MockWeatherData.currentWeather,
    hourlyForecasts: List<HourlyForecast> = MockWeatherData.hourlyForecasts,
    tenDayForecasts: List<DailyForecast> = MockWeatherData.tenDayForecasts
) {
    var locationList by remember { mutableStateOf(locations) }
    val selectedLocation = locationList.firstOrNull { it.isSelected } ?: locations.first()

    // Outer Purple Gradient Screen Background
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        OuterPurpleBackgroundTop,
                        OuterPurpleBackgroundBottom
                    )
                )
            )
            .padding(horizontal = 16.dp, vertical = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        // Phone-style Content Container
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .shadow(16.dp, RoundedCornerShape(36.dp))
                .border(2.dp, PhoneFrameBorder, RoundedCornerShape(36.dp))
                .clip(RoundedCornerShape(36.dp)),
            color = PhoneFrameBackground,
            shape = RoundedCornerShape(36.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Phone Camera Notch Indicator
                Box(
                    modifier = Modifier
                        .width(70.dp)
                        .height(5.dp)
                        .background(Color(0xFF2B2342), CircleShape)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Scrollable Weather Content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    // Location List Chips at top
                    LocationListHeader(
                        locations = locationList,
                        onLocationSelected = { clicked ->
                            locationList = locationList.map {
                                it.copy(isSelected = it.id == clicked.id)
                            }
                        }
                    )

                    // Location Pin & Selected Location Header
                    LocationTitleHeader(
                        locationName = selectedLocation.name,
                        region = currentWeather.region
                    )

                    // Main Current Temperature Reading & Condition
                    CurrentWeatherDisplay(
                        weather = currentWeather
                    )

                    // Emergency Weather Alert Card
                    currentWeather.alert?.let { alert ->
                        EmergencyWeatherAlertCard(alert = alert)
                    }

                    // Hourly Forecast Card
                    HourlyForecastCard(
                        forecasts = hourlyForecasts
                    )

                    // 10-Day Outlook Card
                    TenDayOutlookCard(
                        forecasts = tenDayForecasts
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun SolWeatherScreenPreview() {
    SolWeatherAppTheme {
        SolWeatherScreen()
    }
}
