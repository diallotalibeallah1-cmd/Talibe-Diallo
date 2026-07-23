package com.example.data.repository

import com.example.R
import com.example.data.local.ArticleDao
import com.example.data.local.RadioDao
import com.example.data.local.SavedArticle
import com.example.data.local.FavoriteRadio
import com.example.data.model.CityWeather
import com.example.data.model.CulturalEvent
import com.example.data.model.CurrencyRate
import com.example.data.model.DishRecipe
import com.example.data.model.NewsArticle
import com.example.data.model.RadioStation
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AppRepository(
    private val articleDao: ArticleDao,
    private val radioDao: RadioDao
) {

    // --- Saved Articles ---
    val savedArticles: Flow<List<SavedArticle>> = articleDao.getAllSavedArticles()

    fun isArticleSaved(id: String): Flow<Boolean> = articleDao.isArticleSaved(id)

    suspend fun toggleSaveArticle(article: NewsArticle) {
        val saved = SavedArticle(
            id = article.id,
            title = article.title,
            category = article.category,
            summary = article.summary,
            content = article.content,
            source = article.source,
            timeAgo = article.timeAgo,
            imageUrl = article.imageUrl
        )
        articleDao.insertArticle(saved)
    }

    suspend fun removeArticle(id: String) {
        articleDao.deleteArticleById(id)
    }

    // --- Favorite Radios ---
    val favoriteRadios: Flow<List<FavoriteRadio>> = radioDao.getFavoriteRadios()

    fun isRadioFavorite(id: String): Flow<Boolean> = radioDao.isRadioFavorite(id)

    suspend fun toggleFavoriteRadio(radio: RadioStation) {
        val fav = FavoriteRadio(
            id = radio.id,
            name = radio.name,
            frequency = radio.frequency,
            streamUrl = radio.streamUrl,
            genre = radio.genre
        )
        radioDao.insertFavoriteRadio(fav)
    }

    suspend fun removeFavoriteRadio(id: String) {
        radioDao.deleteFavoriteRadioById(id)
    }

    // --- Mock Articles Data (Côte d'Ivoire Actualités) ---
    fun getNewsArticles(): List<NewsArticle> {
        return listOf(
            NewsArticle(
                id = "art_1",
                title = "Économie du Cacao: La Côte d'Ivoire franchit une nouvelle étape dans la transformation locale",
                category = "Économie",
                summary = "Les nouvelles usines de broyage à San-Pédro et Abidjan renforcent la valeur ajoutée du cacao ivoirien sur le marché mondial.",
                content = """
                    Abidjan, Côte d'Ivoire - Le secteur cacaoyer ivoirien continue sa mue stratégique. Premier producteur mondial avec plus de 40% de l'offre globale, le pays intensifie ses investissements dans la transformation locale de ses fèves de cacao.
                    
                    Lors de la cérémonie d'inauguration du nouveau complexe industriel de San-Pédro, le Ministre de l'Agriculture a souligné la volonté ferme de la Côte d'Ivoire de transformer au moins 50% de sa récolte nationale d'ici la fin de la campagne.
                    
                    Cette initiative créera plus de 15 000 emplois directs et indirects pour la jeunesse ivoirienne, tout en garantissant un meilleur prix d'achat bord champ aux producteurs locaux grâce aux mécanismes de régulation du Conseil du Café-Cacao.
                """.trimIndent(),
                source = "AIP - Agence Ivoirienne de Presse",
                timeAgo = "Il y a 25 min",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 4,
                isTrending = true
            ),
            NewsArticle(
                id = "art_2",
                title = "CAN & Sports: Les Éléphants préparent activement leurs prochaines échéances internationales",
                category = "Sports",
                summary = "Le sélectionneur national a dévoilé la liste officielle des joueurs convoqués pour le stage de préparation à Yamoussoukro.",
                content = """
                    Yamoussoukro - L'équipe nationale de football de Côte d'Ivoire, championne d'Afrique en titre, a entamé sa mise en vert au Stade Charles Konan Banny de Yamoussoukro.
                    
                    Sous la houlette de l'encadrement technique, les Éléphants effectueront trois séances d'entraînement intensives axées sur la tactique offensive et la cohésion de groupe.
                    
                    Les cadres de la sélection ont exprimé leur enthousiasme à l'idée de communier à nouveau avec le public du Bélier avant les rencontres décisives du mois.
                """.trimIndent(),
                source = "Fraternité Matin Sports",
                timeAgo = "Il y a 1 heure",
                drawableRes = R.drawable.img_ivory_coast_culture,
                readTimeMinutes = 3,
                isTrending = true
            ),
            NewsArticle(
                id = "art_3",
                title = "FEMUA 2026: Magic System annonce une édition exceptionnelle axée sur l'innovation et la jeunesse",
                category = "Culture",
                summary = "Anoumabo s'apprête à accueillir les plus grands artistes de la scène africaine et internationale pour la grande fête du Zouglou.",
                content = """
                    Marcory Anoumabo - Le Festival des Musiques Urbaines d'Anoumabo (FEMUA) revient en force. A'salfo et le groupe Magic System ont présenté le programme officiel de la 17e édition.
                    
                    Au menu : des concerts géants gratuits, des ateliers de formation aux métiers de la musique pour 500 jeunes, et l'inauguration d'une nouvelle école primaire construite par la Fondation Magic System dans la région des Lacs.
                    
                    Des artistes venus de toute l'Afrique centrale, de l'Ouest et de la diaspora sont attendus pour faire vibrer la capitale économique de la Côte d'Ivoire.
                """.trimIndent(),
                source = "RTI Culture",
                timeAgo = "Il y a 2 heures",
                drawableRes = R.drawable.img_ivory_coast_culture,
                readTimeMinutes = 5,
                isTrending = false
            ),
            NewsArticle(
                id = "art_4",
                title = "Abidjan Tech Hub: L'écosystème startup ivoirien enregistre des levées de fonds records",
                category = "Tech",
                summary = "Les fintechs et agritechs ivoiriennes attirent de plus en plus d'investisseurs de premier plan en Afrique de l'Ouest.",
                content = """
                    Abidjan Plateau - La capitale économique ivoirienne s'affirme comme le pôle technologique majeur de la zone UEMOA. 
                    
                    Les jeunes pousses locales spécialisées dans la numérisation des paiements marchands, la logistique urbaine et la gestion agricole intelligente ont levé plus de 45 milliards de Francs CFA au cours des deux derniers trimestres.
                    
                    Le gouvernement réaffirme son soutien à travers le statut 'Startup Act', offrant un cadre fiscal incitatif et des programmes d'incubation certifiés.
                """.trimIndent(),
                source = "Abidjan.net Tech",
                timeAgo = "Il y a 4 heures",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 4,
                isTrending = false
            ),
            NewsArticle(
                id = "art_5",
                title = "Gastronomie Ivoirienne: Le Garba et l'Attiéké classés parmi les fleurons culinaires régionaux",
                category = "Société",
                summary = "Le fameux plat composé d'attiéké frais et de thon frit avec piments frais continue de séduire les gourmets d'ici et d'ailleurs.",
                content = """
                    Treichville & Cocody - Incontournable de la cuisine de rue ivoirienne, le Garba s'invite désormais à la table des plus grands festivals culinaires d'Afrique.
                    
                    Préparé avec de la semoule de manioc fermentée (attiéké) garnie de morceaux de thon rouge frit dans l'huile chaude et assaisonnée d'oignons, de piments frais et de cubes d'assaisonnement, le Garba est un symbole d'inclusivité et de convivialité nationale.
                """.trimIndent(),
                source = "L'Ivoirien Gourmand",
                timeAgo = "Il y a 6 heures",
                drawableRes = R.drawable.img_ivorian_food,
                readTimeMinutes = 3,
                isTrending = true
            )
        )
    }

    // --- Weather in Major Ivorian Cities ---
    fun getIvoirienneWeather(): List<CityWeather> {
        return listOf(
            CityWeather("Abidjan", "Lagunes (Ebrié)", 29, "Partiellement ensoleillé", 82, 14, 25, 31),
            CityWeather("Yamoussoukro", "Bélier (Capitale)", 31, "Ensoleillé", 68, 10, 23, 33),
            CityWeather("San-Pédro", "Bas-Sassandra (Littoral)", 28, "Averses tropicales", 88, 18, 24, 29),
            CityWeather("Bouaké", "Vallée du Bandama", 32, "Soleil brillant", 58, 12, 22, 34),
            CityWeather("Korhogo", "Savanes (Nord)", 34, "Chaud & Sec", 45, 15, 21, 36),
            CityWeather("Man", "Dix-Huit Montagnes", 27, "Douce brise de montagne", 75, 8, 20, 28)
        )
    }

    // --- Live Radio Streams ---
    fun getRadioStations(): List<RadioStation> {
        return listOf(
            RadioStation(
                id = "rad_1",
                name = "RTI Radio Côte d'Ivoire",
                frequency = "88.0 FM",
                streamUrl = "https://stream.rti.ci/live/radio-ci.m3u8",
                slogan = "La voix de la nation ivoirienne",
                genre = "Information & Culture"
            ),
            RadioStation(
                id = "rad_2",
                name = "Fréquence 2",
                frequency = "92.0 FM",
                streamUrl = "https://stream.rti.ci/live/frequence2.m3u8",
                slogan = "La radio jeunes et divertissement d'Abidjan",
                genre = "Zouglou & Afrobeats"
            ),
            RadioStation(
                id = "rad_3",
                name = "Radio Nostalgie Abidjan",
                frequency = "101.1 FM",
                streamUrl = "http://nostalgie.ice.infomaniak.ch/nostalgie-128.mp3",
                slogan = "Les plus grands hits d'hier et d'aujourd'hui",
                genre = "Hits & Rétro"
            ),
            RadioStation(
                id = "rad_4",
                name = "Radio Jam FM",
                frequency = "99.3 FM",
                streamUrl = "http://stream.radiojam.ci/jam",
                slogan = "100% Hits en Côte d'Ivoire",
                genre = "Coupe-Décalé & Rap Ivoire"
            ),
            RadioStation(
                id = "rad_5",
                name = "Vibe Radio Abidjan",
                frequency = "98.6 FM",
                streamUrl = "http://vibe.ice.infomaniak.ch/vibe-128.mp3",
                slogan = "Le son d'Abidjan en direct",
                genre = "Urban & Afropop"
            )
        )
    }

    // --- Cultural Events Agenda ---
    fun getCulturalEvents(): List<CulturalEvent> {
        return listOf(
            CulturalEvent(
                id = "ev_1",
                title = "FEMUA - Festival des Musiques Urbaines d'Anoumabo",
                date = "15 - 20 Avril 2026",
                location = "Anoumabo, Abidjan & San-Pédro",
                description = "Le rendez-vous musical majeur d'Afrique de l'Ouest avec concerts, panels et actions sociales.",
                category = "Festival Musique"
            ),
            CulturalEvent(
                id = "ev_2",
                title = "Popo Carnaval de Bonoua",
                date = "2 - 14 Mai 2026",
                location = "Bonoua (Sud-Est)",
                description = "Carnaval traditionnel Abouré célébrant la richesse patrimoniale avec défilés de masques et danses populaires.",
                category = "Patrimoine & Carnaval"
            ),
            CulturalEvent(
                id = "ev_3",
                title = "Abidjan Jazz Festival",
                date = "12 - 15 Novembre 2026",
                location = "Institut Français d'Abidjan (Plateau)",
                description = "Performances virtuoses fusionnant le Jazz international et les sonorités traditionnelles africaines.",
                category = "Concert Live"
            ),
            CulturalEvent(
                id = "ev_4",
                title = "Festa-Dance & Zouglou Night",
                date = "Chaque Samedi Soir",
                location = "Zone 4 & Yopougon Rue Princesse",
                description = "Ambiance live authentique dans les maquis d'Abidjan avec orchestres Zouglou en direct.",
                category = "Vie Nocturne"
            )
        )
    }

    // --- Gastronomy / Recipes ---
    fun getIvoirienneRecipes(): List<DishRecipe> {
        return listOf(
            DishRecipe(
                id = "rec_1",
                name = "Garba National (Attiéké & Thon Frit)",
                description = "Le plat roi de la jeunesse ivoirienne et des maquis d'Abidjan.",
                prepTime = "20 min",
                difficulty = "Facile",
                ingredients = listOf(
                    "Attiéké frais (semoule de manioc)",
                    "Steak de thon frais (thon rouge ou blanc)",
                    "Oignons rouges émincés",
                    "Piments frais (piment vert/rouge écroûté)",
                    "Cube d'assaisonnement",
                    "Huile de friture chaude",
                    "Sel & Poivre"
                ),
                tips = "Versez un filet d'huile chaude de friture du poisson directement sur l'attiéké avant de mélanger les oignons et piments!"
            ),
            DishRecipe(
                id = "rec_2",
                name = "Kedjenou de Poulet à la Canare",
                description = "Un ragoût traditionnel étouffé en terre cuite sans ajout d'eau.",
                prepTime = "45 min",
                difficulty = "Moyenne",
                ingredients = listOf(
                    "1 poulet entier découpé en morceaux",
                    "4 tomates fraîches mûres",
                    "2 oignons émincés",
                    "3 gousses d'ail & du gingembre râpé",
                    "Feuilles de laurier & thym frais",
                    "Piments entiers non percés"
                ),
                tips = "Scellez la marmite en terre avec une feuille de banane ou de papier aluminium et secouez énergiquement toutes les 10 minutes!"
            ),
            DishRecipe(
                id = "rec_3",
                name = "Placali Sauce Graine ou Sauce Gombo",
                description = "Pâte de manioc fermentée accompagnée d'une sauce onctueuse garnie de crabes et viande fumée.",
                prepTime = "1h 15 min",
                difficulty = "Traditionnel",
                ingredients = listOf(
                    "Pâte de manioc pour Placali",
                    "Graines de palmier ou gombo frais pisté",
                    "Crabes de lagune & poisson fumé",
                    "Viande de bœuf ou tripes fumées",
                    "Piment de table"
                ),
                tips = "Remuez vigoureusement le placali au bâton dans l'eau bouillante jusqu'à obtention d'une consistance élastique et translucide."
            )
        )
    }

    // --- Currency Conversion ---
    fun getCurrencyRates(): List<CurrencyRate> {
        return listOf(
            CurrencyRate("Euro", "EUR", "€", 655.957),
            CurrencyRate("Dollar US", "USD", "$", 605.50),
            CurrencyRate("Livre Sterling", "GBP", "£", 772.10),
            CurrencyRate("Dollar Canadien", "CAD", "C$", 445.20),
            CurrencyRate("Yen Japonais", "JPY", "¥", 3.92)
        )
    }
}
