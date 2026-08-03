package com.example.data.model

data class PointOfInterest(
    val id: String,
    val name: String,
    val category: String, // "Villes & Villages", "Sites Touristiques", "Hôtels & Hébergements", "Restaurants & Maquis", "Hôpitaux & Santé", "Sécurité & Commissariats", "Administrations", "Écoles & Universités", "Marchés Traditionnels"
    val description: String,
    val address: String = "",
    val gpsCoordinates: String = "", // e.g. "5.3364, -4.0267"
    val rating: Double = 4.8,
    val imageUrl: String = ""
)

data class RegionInfo(
    val id: String,
    val name: String,
    val district: String, // e.g. "District Autonome d'Abidjan", "District des Lacs"
    val chefLieu: String, // Main city
    val description: String,
    val populationApprox: String,
    val surfaceArea: String,
    val townsAndVillages: List<String>,
    val communes: List<String> = emptyList(),
    val villagesAndQuartiers: List<String> = emptyList(),
    val pointsOfInterest: List<PointOfInterest>
)

data class HistoryArticle(
    val id: String,
    val categoryKey: String, // e.g. "royaumes", "peuples", "traditions", "coutumes", "langues", "personnages", "evenements", "monuments", "sites_classes", "fetes", "legendes"
    val categoryTitle: String,
    val title: String,
    val periodOrEra: String,
    val summary: String,
    val content: String,
    val keyFacts: List<String> = emptyList(),
    val location: String = "",
    val imageUrl: String = "",
    val drawableRes: Int? = null
)
