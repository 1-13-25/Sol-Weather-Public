package com.example.solweatherapp.ui.model

enum class WeatherConditionType {
    SUNNY,
    PARTLY_CLOUDY,
    CLOUDY,
    RAINY,
    THUNDERSTORM,
    SNOWY
}

data class LocationItem(
    val id: String,
    val name: String,
    val isCurrent: Boolean = false,
    val isSelected: Boolean = false
)

data class WeatherAlert(
    val title: String,
    val headline: String,
    val detail: String,
    val timeRemaining: String
)

data class HourlyForecast(
    val time: String,
    val condition: WeatherConditionType,
    val temperature: Int,
    val precipChance: Int
)

data class DailyForecast(
    val day: String,
    val condition: WeatherConditionType,
    val lowTemp: Int,
    val highTemp: Int,
    val currentRangeMin: Int = 50,
    val currentRangeMax: Int = 90,
    val precipChance: Int = 0
)

data class CurrentWeather(
    val locationName: String,
    val region: String,
    val temperature: Int,
    val condition: String,
    val uvIndex: Int,
    val uvDescription: String,
    val highTemp: Int,
    val lowTemp: Int,
    val precipitationChance: Int,
    val alert: WeatherAlert? = null
)

data class SavedLocationItem(
    val id: String,
    val name: String,
    val subtitle: String,
    val time: String,
    val temperature: Int,
    val condition: String,
    val conditionType: WeatherConditionType,
    val highTemp: Int,
    val lowTemp: Int,
    val isCurrentLocation: Boolean = false
)

object MockWeatherData {
    val locations = listOf(
        LocationItem(id = "1", name = "Rohnert Park", isCurrent = true, isSelected = true),
        LocationItem(id = "2", name = "San Francisco", isCurrent = false, isSelected = false),
        LocationItem(id = "3", name = "Santa Rosa", isCurrent = false, isSelected = false),
        LocationItem(id = "4", name = "Oakland", isCurrent = false, isSelected = false)
    )

    val savedLocations = listOf(
        SavedLocationItem(
            id = "1",
            name = "Rohnert Park CA",
            subtitle = "My Location",
            time = "12:45 PM",
            temperature = 99,
            condition = "Partly cloudy",
            conditionType = WeatherConditionType.PARTLY_CLOUDY,
            highTemp = 102,
            lowTemp = 68,
            isCurrentLocation = true
        ),
        SavedLocationItem(
            id = "2",
            name = "London",
            subtitle = "United Kingdom",
            time = "8:45 PM",
            temperature = 12,
            condition = "Light rain",
            conditionType = WeatherConditionType.RAINY,
            highTemp = 15,
            lowTemp = 8
        ),
        SavedLocationItem(
            id = "3",
            name = "Tokyo",
            subtitle = "Japan",
            time = "4:45 AM",
            temperature = 21,
            condition = "Clear skies",
            conditionType = WeatherConditionType.SUNNY,
            highTemp = 24,
            lowTemp = 14
        )
    )

    val alert = WeatherAlert(
        title = "EMERGENCY WEATHER ALERT",
        headline = "Excessive Heat Warning in Effect",
        detail = "Dangerously hot conditions with temperatures up to 98°F expected. Drink plenty of fluids and stay in air conditioning.",
        timeRemaining = "Until 8:00 PM PDT"
    )

    val currentWeather = CurrentWeather(
        locationName = "Rohnert Park",
        region = "California",
        temperature = 74,
        condition = "Scattered Clouds",
        uvIndex = 6,
        uvDescription = "High Risk",
        highTemp = 78,
        lowTemp = 52,
        precipitationChance = 15,
        alert = alert
    )

    val hourlyForecasts = listOf(
        HourlyForecast("Now", WeatherConditionType.PARTLY_CLOUDY, 74, 15),
        HourlyForecast("12 PM", WeatherConditionType.SUNNY, 76, 10),
        HourlyForecast("1 PM", WeatherConditionType.SUNNY, 78, 5),
        HourlyForecast("2 PM", WeatherConditionType.SUNNY, 78, 5),
        HourlyForecast("3 PM", WeatherConditionType.PARTLY_CLOUDY, 77, 10),
        HourlyForecast("4 PM", WeatherConditionType.PARTLY_CLOUDY, 75, 15),
        HourlyForecast("5 PM", WeatherConditionType.CLOUDY, 73, 20),
        HourlyForecast("6 PM", WeatherConditionType.RAINY, 69, 45),
        HourlyForecast("7 PM", WeatherConditionType.RAINY, 66, 60),
        HourlyForecast("8 PM", WeatherConditionType.CLOUDY, 63, 30),
        HourlyForecast("9 PM", WeatherConditionType.PARTLY_CLOUDY, 60, 15)
    )

    val tenDayForecasts = listOf(
        DailyForecast("Today", WeatherConditionType.PARTLY_CLOUDY, 52, 78, precipChance = 15),
        DailyForecast("Fri", WeatherConditionType.SUNNY, 54, 82, precipChance = 0),
        DailyForecast("Sat", WeatherConditionType.SUNNY, 56, 85, precipChance = 0),
        DailyForecast("Sun", WeatherConditionType.THUNDERSTORM, 58, 76, precipChance = 70),
        DailyForecast("Mon", WeatherConditionType.RAINY, 51, 68, precipChance = 85),
        DailyForecast("Tue", WeatherConditionType.CLOUDY, 49, 65, precipChance = 30),
        DailyForecast("Wed", WeatherConditionType.PARTLY_CLOUDY, 50, 70, precipChance = 10),
        DailyForecast("Thu", WeatherConditionType.SUNNY, 53, 74, precipChance = 5),
        DailyForecast("Fri", WeatherConditionType.SUNNY, 55, 79, precipChance = 0),
        DailyForecast("Sat", WeatherConditionType.PARTLY_CLOUDY, 54, 77, precipChance = 10)
    )
}
