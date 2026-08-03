package com.example.data.model

data class NewsSource(
    val id: String,
    val name: String,
    val shortName: String,
    val websiteUrl: String,
    val iconEmoji: String = "📰",
    val description: String = ""
)

data class NewsArticle(
    val id: String,
    val title: String,
    val category: String,
    val summary: String,
    val content: String,
    val source: String,
    val timeAgo: String,
    val publishedDate: String = "24 Juillet 2026",
    val imageUrl: String = "",
    val drawableRes: Int? = null,
    val readTimeMinutes: Int = 3,
    val isTrending: Boolean = false,
    val originalUrl: String = "https://www.aip.ci",
    val keyQuote: String? = null,
    val keyPoints: List<String> = emptyList(),
    val sourceIconEmoji: String = "📰",
    val tags: List<String> = emptyList()
)

data class DailyForecast(
    val dayName: String,
    val dateText: String,
    val condition: String,
    val iconEmoji: String,
    val minTemp: Int,
    val maxTemp: Int,
    val rainRiskPercent: Int
)

data class CityWeather(
    val cityName: String,
    val region: String,
    val tempCelsius: Int,
    val condition: String,
    val humidityPercent: Int,
    val windKmH: Int,
    val windDirection: String = "S-O",
    val feelsLikeCelsius: Int = 30,
    val rainRiskPercent: Int = 15,
    val minTemp: Int = 24,
    val maxTemp: Int = 32,
    val sunriseTime: String = "06:12",
    val sunsetTime: String = "18:28",
    val weeklyForecast: List<DailyForecast> = emptyList()
)

data class CurrencyRate(
    val currencyName: String,
    val code: String,
    val symbol: String,
    val xofValue: Double,
    val flagEmoji: String = "🌐"
)

data class PublicHoliday(
    val id: String,
    val name: String,
    val dateText: String,
    val dayOfWeek: String,
    val description: String,
    val category: String,
    val isPassed: Boolean = false
)

data class EmergencyContact(
    val id: String,
    val serviceName: String,
    val shortCode: String,
    val phoneNumber: String,
    val iconEmoji: String,
    val description: String,
    val category: String
)

data class RadioStation(
    val id: String,
    val name: String,
    val frequency: String,
    val streamUrl: String,
    val slogan: String,
    val genre: String,
    val isLive: Boolean = true
)

data class CulturalEvent(
    val id: String,
    val title: String,
    val date: String,
    val location: String,
    val description: String,
    val category: String
)

data class DishRecipe(
    val id: String,
    val name: String,
    val description: String,
    val prepTime: String,
    val difficulty: String,
    val ingredients: List<String>,
    val tips: String
)
