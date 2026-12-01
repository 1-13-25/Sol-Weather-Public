package com.example.solweatherapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.solweatherapp.ui.components.LocationPinIcon
import com.example.solweatherapp.ui.components.SunnyIcon
import com.example.solweatherapp.ui.components.WeatherConditionIcon
import com.example.solweatherapp.ui.model.MockWeatherData
import com.example.solweatherapp.ui.model.SavedLocationItem
import com.example.solweatherapp.ui.model.WeatherConditionType
import com.example.solweatherapp.ui.theme.CardBackground
import com.example.solweatherapp.ui.theme.LocationChipSelected
import com.example.solweatherapp.ui.theme.OuterPurpleBackgroundBottom
import com.example.solweatherapp.ui.theme.OuterPurpleBackgroundTop
import com.example.solweatherapp.ui.theme.PhoneFrameBackground
import com.example.solweatherapp.ui.theme.PhoneFrameBorder
import com.example.solweatherapp.ui.theme.SolWeatherAppTheme
import com.example.solweatherapp.ui.theme.TextMuted
import com.example.solweatherapp.ui.theme.TextPrimary
import com.example.solweatherapp.ui.theme.TextSecondary

@Composable
fun SavedLocationsScreen(
    modifier: Modifier = Modifier,
    locations: List<SavedLocationItem> = MockWeatherData.savedLocations
) {
    var searchQuery by remember { mutableStateOf("") }
    var isCelsius by remember { mutableStateOf(false) }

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
                modifier = Modifier.fillMaxSize()
            ) {
                // Top Notch & Main Scroll Area
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Phone Notch Indicator
                    Box(
                        modifier = Modifier
                            .width(70.dp)
                            .height(5.dp)
                            .background(Color(0xFF2B2342), CircleShape)
                            .align(Alignment.CenterHorizontally)
                    )

                    // Header Row with Title, Subtitle, & Celsius Toggle
                    SavedLocationsHeader(
                        isCelsius = isCelsius,
                        onCelsiusToggle = { isCelsius = !isCelsius }
                    )

                    // Search Bar with Search and Clear icons
                    SearchBarView(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it },
                        onClear = { searchQuery = "" }
                    )

                    // Location Search Result Card with "+ Save" Button
                    SearchResultCard(
                        cityName = "Seattle, WA",
                        country = "United States • 65°",
                        onSave = {}
                    )

                    // Section Heading: "My locations · 3" and "Edit"
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "My locations · ${locations.size}",
                            color = TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Edit",
                            color = LocationChipSelected,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.clickable { }
                        )
                    }

                    // Saved Weather Location Cards
                    locations.forEach { location ->
                        SavedLocationCardItem(
                            item = location,
                            displayCelsius = isCelsius
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Bottom Navigation Bar
                SavedLocationsBottomBar()
            }
        }
    }
}

@Composable
private fun SavedLocationsHeader(
    isCelsius: Boolean,
    onCelsiusToggle: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Saved locations",
                color = TextPrimary,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Your places, a little closer.",
                color = TextMuted,
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal
            )
        }

        // Celsius / Fahrenheit Toggle Button
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFF261D3A),
            modifier = Modifier
                .border(1.dp, Color(0xFF453666), RoundedCornerShape(20.dp))
                .clickable { onCelsiusToggle() }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (!isCelsius) LocationChipSelected else Color.Transparent
                ) {
                    Text(
                        text = "°F",
                        color = if (!isCelsius) Color.White else TextMuted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(modifier = Modifier.width(2.dp))
                Surface(
                    shape = CircleShape,
                    color = if (isCelsius) LocationChipSelected else Color.Transparent
                ) {
                    Text(
                        text = "°C",
                        color = if (isCelsius) Color.White else TextMuted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchBarView(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF241C38)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Search Icon 🔍
            Text(
                text = "🔍",
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(10.dp))

            // Text Input / Placeholder
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = "Search for a city or airport...",
                        color = TextMuted,
                        fontSize = 14.sp
                    )
                }
                TextField(
                    value = query,
                    onValueChange = onQueryChange,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(24.dp)
                )
            }

            // Clear Icon ✕
            if (query.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(Color(0xFF382A52), CircleShape)
                        .clickable { onClear() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✕",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchResultCard(
    cityName: String,
    country: String,
    onSave: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF1E172F),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF3A2C59))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LocationPinIcon(size = 20.dp, color = Color(0xFFAB7BFF))
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = cityName,
                        color = TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = country,
                        color = TextMuted,
                        fontSize = 12.sp
                    )
                }
            }

            // "+ Save" Button
            Button(
                onClick = onSave,
                colors = ButtonDefaults.buttonColors(containerColor = LocationChipSelected),
                shape = RoundedCornerShape(20.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    horizontal = 14.dp,
                    vertical = 6.dp
                ),
                modifier = Modifier.height(34.dp)
            ) {
                Text(
                    text = "+ Save",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun SavedLocationCardItem(
    item: SavedLocationItem,
    displayCelsius: Boolean
) {
    val tempDisplay = if (displayCelsius) {
        val c = ((item.temperature - 32) * 5) / 9
        "$c°"
    } else {
        "${item.temperature}°"
    }

    val highDisplay = if (displayCelsius) {
        val c = ((item.highTemp - 32) * 5) / 9
        "$c°"
    } else {
        "${item.highTemp}°"
    }

    val lowDisplay = if (displayCelsius) {
        val c = ((item.lowTemp - 32) * 5) / 9
        "$c°"
    } else {
        "${item.lowTemp}°"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (item.isCurrentLocation) Color(0xFF2C1F47) else CardBackground
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column {
                // Top Row: Location Name & Temperature
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = item.name,
                                color = TextPrimary,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )
                            if (item.isCurrentLocation) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "📍",
                                    fontSize = 12.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${item.subtitle} • ${item.time}",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }

                    // Temperature Reading
                    Text(
                        text = tempDisplay,
                        color = TextPrimary,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Bottom Row: Weather Condition & High/Low Temp
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        WeatherConditionIcon(
                            condition = item.conditionType,
                            size = 22.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = item.condition,
                            color = TextSecondary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Text(
                        text = "H: $highDisplay  L: $lowDisplay",
                        color = TextMuted,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun SavedLocationsBottomBar() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF141021),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF271F38))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Item 1: Weather
            BottomNavItem(
                icon = "☀️",
                label = "Weather",
                isSelected = false
            )

            // Item 2: Locations (Selected)
            BottomNavItem(
                icon = "📍",
                label = "Locations",
                isSelected = true
            )

            // Item 3: Settings
            BottomNavItem(
                icon = "⚙️",
                label = "Settings",
                isSelected = false
            )
        }
    }
}

@Composable
private fun BottomNavItem(
    icon: String,
    label: String,
    isSelected: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { }
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Text(
            text = icon,
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            color = if (isSelected) LocationChipSelected else TextMuted,
            fontSize = 11.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun SavedLocationsScreenPreview() {
    SolWeatherAppTheme {
        SavedLocationsScreen()
    }
}
