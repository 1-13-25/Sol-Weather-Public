package com.example.solweatherapp.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.solweatherapp.ui.model.CurrentWeather
import com.example.solweatherapp.ui.model.DailyForecast
import com.example.solweatherapp.ui.model.HourlyForecast
import com.example.solweatherapp.ui.model.LocationItem
import com.example.solweatherapp.ui.model.WeatherAlert
import com.example.solweatherapp.ui.theme.AlertRedBackground
import com.example.solweatherapp.ui.theme.AlertRedBorder
import com.example.solweatherapp.ui.theme.AlertRedText
import com.example.solweatherapp.ui.theme.CardBackground
import com.example.solweatherapp.ui.theme.LocationChipSelected
import com.example.solweatherapp.ui.theme.LocationChipUnselected
import com.example.solweatherapp.ui.theme.RainBlue
import com.example.solweatherapp.ui.theme.TempBarMax
import com.example.solweatherapp.ui.theme.TempBarMin
import com.example.solweatherapp.ui.theme.TextMuted
import com.example.solweatherapp.ui.theme.TextPrimary
import com.example.solweatherapp.ui.theme.TextSecondary
import com.example.solweatherapp.ui.theme.UVOrange

@Composable
fun LocationListHeader(
    locations: List<LocationItem>,
    onLocationSelected: (LocationItem) -> Unit = {},
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp)
    ) {
        items(locations) { item ->
            val isSelected = item.isSelected
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (isSelected) LocationChipSelected else LocationChipUnselected,
                modifier = Modifier.clickable { onLocationSelected(item) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (item.isCurrent) {
                        LocationPinIcon(
                            color = if (isSelected) Color.White else TextSecondary,
                            size = 14.dp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(
                        text = item.name,
                        color = if (isSelected) Color.White else TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun LocationTitleHeader(
    locationName: String,
    region: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            LocationPinIcon(size = 24.dp, color = Color(0xFFAB7BFF))
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = locationName,
                    color = TextPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = region,
                    color = TextMuted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun CurrentWeatherDisplay(
    weather: CurrentWeather,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Large Temperature Reading
        Text(
            text = "${weather.temperature}°",
            color = TextPrimary,
            fontSize = 76.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = (-2).sp
        )

        // Weather Description
        Text(
            text = weather.condition,
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        // UV Index & Weather Details Pills
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFF2C2344)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(UVOrange, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "UV ${weather.uvIndex} • ${weather.uvDescription}",
                        color = TextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // High / Low & Precipitation
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "H: ${weather.highTemp}°  L: ${weather.lowTemp}°",
                color = TextSecondary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "  •  ",
                color = TextMuted,
                fontSize = 14.sp
            )
            Text(
                text = "🌧 ${weather.precipitationChance}% Precip",
                color = RainBlue,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun EmergencyWeatherAlertCard(
    alert: WeatherAlert,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, AlertRedBorder, RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AlertRedBackground)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Alert Icon ⚠️
                Surface(
                    shape = CircleShape,
                    color = AlertRedBorder.copy(alpha = 0.2f),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "⚠️",
                            fontSize = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = alert.title,
                        color = AlertRedText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = alert.headline,
                        color = TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = alert.timeRemaining,
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = alert.detail,
                color = TextSecondary,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun HourlyForecastCard(
    forecasts: List<HourlyForecast>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "⏰",
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Hourly Forecast",
                    color = TextMuted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Horizontal Scroll List
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp)
            ) {
                items(forecasts) { forecast ->
                    HourlyItemView(forecast)
                }
            }
        }
    }
}

@Composable
private fun HourlyItemView(forecast: HourlyForecast) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = forecast.time,
            color = if (forecast.time == "Now") TextPrimary else TextSecondary,
            fontSize = 13.sp,
            fontWeight = if (forecast.time == "Now") FontWeight.Bold else FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(8.dp))

        WeatherConditionIcon(
            condition = forecast.condition,
            size = 28.dp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${forecast.temperature}°",
            color = TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )

        if (forecast.precipChance > 0) {
            Text(
                text = "${forecast.precipChance}%",
                color = RainBlue,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        } else {
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@Composable
fun TenDayOutlookCard(
    forecasts: List<DailyForecast>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📅",
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "10-Day Outlook",
                    color = TextMuted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Daily forecast items
            val overallMin = forecasts.minOfOrNull { it.lowTemp } ?: 45
            val overallMax = forecasts.maxOfOrNull { it.highTemp } ?: 90

            forecasts.forEachIndexed { index, forecast ->
                DailyItemRow(
                    forecast = forecast,
                    overallMin = overallMin,
                    overallMax = overallMax
                )
                if (index < forecasts.size - 1) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(0.5.dp)
                            .background(Color(0xFF2E2645))
                    )
                }
            }
        }
    }
}

@Composable
private fun DailyItemRow(
    forecast: DailyForecast,
    overallMin: Int,
    overallMax: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Day Name
        Text(
            text = forecast.day,
            color = if (forecast.day == "Today") TextPrimary else TextSecondary,
            fontSize = 14.sp,
            fontWeight = if (forecast.day == "Today") FontWeight.Bold else FontWeight.Medium,
            modifier = Modifier.width(54.dp)
        )

        // Weather Icon
        WeatherConditionIcon(
            condition = forecast.condition,
            size = 24.dp
        )

        // Precip % if significant
        Box(
            modifier = Modifier.width(42.dp),
            contentAlignment = Alignment.Center
        ) {
            if (forecast.precipChance >= 20) {
                Text(
                    text = "${forecast.precipChance}%",
                    color = RainBlue,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Low Temp
        Text(
            text = "${forecast.lowTemp}°",
            color = TextSecondary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.End,
            modifier = Modifier.width(32.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Temp Range Bar
        TemperatureRangeBar(
            lowTemp = forecast.lowTemp,
            highTemp = forecast.highTemp,
            overallMin = overallMin,
            overallMax = overallMax,
            isToday = forecast.day == "Today",
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // High Temp
        Text(
            text = "${forecast.highTemp}°",
            color = TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start,
            modifier = Modifier.width(32.dp)
        )
    }
}

@Composable
private fun TemperatureRangeBar(
    lowTemp: Int,
    highTemp: Int,
    overallMin: Int,
    overallMax: Int,
    isToday: Boolean,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier.height(6.dp)
    ) {
        val totalRange = (overallMax - overallMin).coerceAtLeast(1).toFloat()
        val w = size.width
        val h = size.height

        // Background Track
        drawRoundRect(
            color = Color(0xFF171224),
            size = Size(w, h),
            cornerRadius = CornerRadius(h / 2, h / 2)
        )

        // Active Segment
        val startFraction = ((lowTemp - overallMin) / totalRange).coerceIn(0f, 1f)
        val endFraction = ((highTemp - overallMin) / totalRange).coerceIn(0f, 1f)

        val startX = startFraction * w
        val activeWidth = (endFraction - startFraction) * w

        if (activeWidth > 0) {
            drawRoundRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(TempBarMin, TempBarMax)
                ),
                topLeft = Offset(startX, 0f),
                size = Size(activeWidth, h),
                cornerRadius = CornerRadius(h / 2, h / 2)
            )

            // Current temperature dot indicator if Today
            if (isToday) {
                val currentTemp = 74 // current temp
                val currentFraction = ((currentTemp - overallMin) / totalRange).coerceIn(0f, 1f)
                val dotX = currentFraction * w
                drawCircle(
                    color = Color.White,
                    radius = 4.dp.toPx(),
                    center = Offset(dotX, h / 2)
                )
            }
        }
    }
}
