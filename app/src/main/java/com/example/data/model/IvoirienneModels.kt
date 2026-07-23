package com.example.data.model

data class NewsArticle(
    val id: String,
    val title: String,
    val category: String, // "À la une", "Économie", "Culture", "Sports", "Tech", "Société"
    val summary: String,
    val content: String,
    val source: String,
    val timeAgo: String,
    val imageUrl: String = "",
    val drawableRes: Int? = null,
    val readTimeMinutes: Int = 3,
    val isTrending: Boolean = false
)

data class CityWeather(
    val cityName: String,
    val region: String,
    val tempCelsius: Int,
    val condition: String, // e.g. "Ensoleillé", "Pluie tropicale", "Nuageux"
    val humidityPercent: Int,
    val windKmH: Int,
    val minTemp: Int,
    val maxTemp: Int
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

data class CurrencyRate(
    val currencyName: String,
    val code: String,
    val symbol: String,
    val xofValue: Double // 1 EUR = 655.957 XOF, 1 USD = 605.50 XOF, 1 CAD = 445.20 XOF
)
