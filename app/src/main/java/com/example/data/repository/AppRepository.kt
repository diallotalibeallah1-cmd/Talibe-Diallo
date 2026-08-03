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

    // --- News Sources List (Accréditées & Fiables) ---
    fun getNewsSources(): List<com.example.data.model.NewsSource> {
        return listOf(
            com.example.data.model.NewsSource("src_aip", "Agence Ivoirienne de Presse", "AIP", "https://www.aip.ci", "🏛️", "Dépêches officielles du gouvernement et des collectivités"),
            com.example.data.model.NewsSource("src_rti", "RTI Info", "RTI", "https://www.rti.ci", "📺", "Chaîne de télévision nationale et radio publique ivoirienne"),
            com.example.data.model.NewsSource("src_abidjan", "Abidjan.net", "Abidjan.net", "https://www.abidjan.net", "🌐", "Le premier portal d'information de Côte d'Ivoire"),
            com.example.data.model.NewsSource("src_fratmat", "Fraternité Matin", "FratMat", "https://www.fratmat.info", "📰", "Quotidien national de référence de la Côte d'Ivoire"),
            com.example.data.model.NewsSource("src_apa", "APA News (Agence Presse Africaine)", "APA", "https://apanews.net", "🌍", "Agence de presse sous-régionale ouest-africaine"),
            com.example.data.model.NewsSource("src_bbc", "BBC News Afrique", "BBC Afrique", "https://www.bbc.com/afrique", "🎙️", "Actualités africaines et internationales vérifiées par la BBC"),
            com.example.data.model.NewsSource("src_rfi", "RFI Afrique", "RFI", "https://www.rfi.fr/fr/afrique", "📻", "Radio France Internationale - Section Afrique"),
            com.example.data.model.NewsSource("src_ja", "Jeune Afrique", "Jeune Afrique", "https://www.jeuneafrique.com", "🌍", "Magazine panafricain d'analyses politiques et économiques"),
            com.example.data.model.NewsSource("src_reuters", "Reuters Côte d'Ivoire", "Reuters", "https://www.reuters.com", "📊", "Actualités financières, marchés et dépêches mondiales")
        )
    }

    // --- Mock Articles Data (Côte d'Ivoire Actualités 12 Catégories) ---
    fun getNewsArticles(): List<NewsArticle> {
        return listOf(
            NewsArticle(
                id = "art_une_1",
                title = "À la Une: Le Métro d'Abidjan franchit une étape historique avec la pose des premiers rails à Port-Bouët",
                category = "À la Une",
                summary = "Le grand projet de transport urbain d'Abidjan entre dans sa phase finale. La ligne 1 permettra de transporter plus de 500 000 passagers par jour entre Anyama et l'Aéroport.",
                content = """
                    Abidjan, Côte d'Ivoire - Une journée mémorable pour la mobilité urbaine dans le Grand Abidjan. Les autorités ministérielles et les équipes d'ingénierie ont assisté ce matin à la pose symbolique des premiers rails de la Ligne 1 du Métro d'Abidjan.
                    
                    Traversant les communes stratégiques d'Anyama, Abobo, Adjamé, Plateau, Treichville, Marcory, Koumassi et Port-Bouët, cette ligne de 37 kilomètres est conçue pour révolutionner les déplacements quotidiens des Abidjanais et réduire les embouteillages de plus de 30%.
                    
                    Le Premier Ministre a souligné la rigueur de l'exécution et l'impact social direct sur le pouvoir d'achat des travailleurs, avec une tarification sociale adaptée.
                """.trimIndent(),
                source = "AIP",
                timeAgo = "Il y a 10 min",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 3,
                isTrending = true,
                originalUrl = "https://www.aip.ci/actu/metro-abidjan-rails",
                keyQuote = "« Le métro d'Abidjan est le symbole concret d'une Côte d'Ivoire moderne, fluide et tournée vers le progrès de ses citoyens. »",
                keyPoints = listOf("37 km de ligne entre Anyama et Port-Bouët", "500 000 passagers transportés quotidiennement", "Création de 2 000 emplois directs lors de l'exploitation"),
                sourceIconEmoji = "🏛️",
                tags = listOf("Transport", "Métro", "Abidjan", "Infrastructures")
            ),
            NewsArticle(
                id = "art_pol_1",
                title = "Politique: Conseil des Ministres restreint sur la décentralisation et le budget des districts autonomes",
                category = "Politique",
                summary = "Le Chef de l'État a donné de nouvelles orientations pour accroître les investissements dans les régions de l'intérieur.",
                content = """
                    Abidjan Plateau - Le Conseil des Ministres s'est réuni au Palais de la Présidence sous la présidence du Chef de l'État pour examiner l'avancement des transferts de compétences aux districts autonomes.
                    
                    L'objectif affiché est d'accélérer l'installation d'équipements de proximité dans les secteurs de la voirie, de l'eau potable et de l'électrification rurale dans les districts des Savanes, du Zanzan et du Bas-Sassandra.
                """.trimIndent(),
                source = "RTI Info",
                timeAgo = "Il y a 25 min",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 4,
                isTrending = true,
                originalUrl = "https://www.rti.ci/info/politique/conseil-ministres-2026",
                keyQuote = "« La décentralisation effective est la clé pour corriger les disparités régionales et soutenir nos territoires. »",
                sourceIconEmoji = "📺",
                tags = listOf("Gouvernement", "Conseil des Ministres", "Décentralisation")
            ),
            NewsArticle(
                id = "art_eco_1",
                title = "Économie: Bourse de BRVM à Abidjan – Record historique de capitalisation franchi",
                category = "Économie",
                summary = "La Bourse Régionale des Valeurs Mobilières dépasse la barre des 10 000 milliards de FCFA de capitalisation boursière grâce aux performances des titres ivoiriens.",
                content = """
                    Abidjan Plateau - Portée par des résultats financiers solides du secteur bancaire et de la distribution d'énergie, la BRVM affiche des indicateurs au vert vif.
                    
                    Les analystes soulignent l'attractivité croissante de la place financière d'Abidjan pour les investisseurs institutionnels internationaux et régionaux.
                """.trimIndent(),
                source = "Abidjan.net",
                timeAgo = "Il y a 45 min",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 4,
                isTrending = true,
                originalUrl = "https://news.abidjan.net/articles/brvm-record-capitalisation",
                keyQuote = "« La confiance des marchés dans l'économie ivoirienne se confirme par cette progression historique. »",
                sourceIconEmoji = "🌐",
                tags = listOf("Économie", "BRVM", "Finance", "Bourse")
            ),
            NewsArticle(
                id = "art_agr_1",
                title = "Agriculture: Campagne Cacaoyère – Le Conseil Café-Cacao annonce une hausse de la prime d'excellence aux producteurs",
                category = "Agriculture",
                summary = "Une rémunération accrue garantissant un revenu décent aux paysans et la promotion du label 'Cacao Équitable Côte d'Ivoire'.",
                content = """
                    Daloa, Côte d'Ivoire - À l'issue des concertations régionales à Daloa et Soubré, les responsables du Conseil du Café-Cacao ont officialisé les nouvelles directives d'achat et de traçabilité des fèves.
                    
                    La Côte d'Ivoire renforce le contrôle de la qualité tout en déployant la carte d'agriculteur numérisée qui permet des paiements directs et sécurisés sur le téléphone mobile des planteurs.
                """.trimIndent(),
                source = "Fraternité Matin",
                timeAgo = "Il y a 1 heure",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 5,
                isTrending = true,
                originalUrl = "https://www.fratmat.info/article/agriculture/cacao-prime-producteurs",
                keyQuote = "« Garantir le juste prix au producteur est un devoir national pour pérenniser notre agriculture. »",
                sourceIconEmoji = "📰",
                tags = listOf("Agriculture", "Cacao", "Café", "Producteurs", "Daloa")
            ),
            NewsArticle(
                id = "art_spo_1",
                title = "Sport: Qualification CAN 2027 – Les Éléphants dominent leur groupe après une démonstration à Yamoussoukro",
                category = "Sport",
                summary = "Victoire net 3-0 des Éléphants de Côte d'Ivoire au Stade Charles Konan Banny devant un public en délire.",
                content = """
                    Yamoussoukro - L'équipe nationale de Côte d'Ivoire a offert une prestation magistrale face à ses adversaires du jour. 
                    
                    Grâce à des réalisations de leurs attaquants vedettes et un milieu de terrain impérial, la Côte d'Ivoire consolide sa première place et valide son billet d'entrée.
                """.trimIndent(),
                source = "APA News",
                timeAgo = "Il y a 2 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_ivory_coast_culture,
                readTimeMinutes = 3,
                isTrending = true,
                originalUrl = "https://apanews.net/sports/elephants-cote-divoire-victoire-yamoussoukro",
                keyQuote = "« Cette équipe nationale incarne la rigueur, le talent et la fierté de tout le peuple ivoirien. »",
                sourceIconEmoji = "🌍",
                tags = listOf("Sport", "Football", "Éléphants", "CAN", "Yamoussoukro")
            ),
            NewsArticle(
                id = "art_cul_1",
                title = "Culture: Le Masque Zaouli et la Danse Abissa inscrits au programme de sauvegarde du patrimoine de l'UNESCO",
                category = "Culture",
                summary = "Une reconnaissance internationale majeure pour la richesse des traditions artisanales et chorégraphiques de Côte d'Ivoire.",
                content = """
                    Grand-Bassam & Man - Célébration des arts vivants de Côte d'Ivoire ! Le Ministère de la Culture et de la Francophonie a accueilli avec fierté l'extension du label international pour le Zaouli du pays Gouro et l'Abissa de Grand-Bassam.
                    
                    Des festivals régionaux d'apprentissage seront organisés pour transmettre ces danses sacrées et masques traditionnels aux nouvelles générations.
                """.trimIndent(),
                source = "RFI Afrique",
                timeAgo = "Il y a 3 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_ivory_coast_culture,
                readTimeMinutes = 4,
                isTrending = false,
                originalUrl = "https://www.rfi.fr/fr/afrique/culture/masque-zaouli-unesco-cote-divoire",
                keyQuote = "« Le Zaouli est une fusion inégalée de grâce, de virtuosité et d'identité culturelle. »",
                sourceIconEmoji = "📻",
                tags = listOf("Culture", "Zaouli", "UNESCO", "Grand-Bassam", "Patrimoine")
            ),
            NewsArticle(
                id = "art_soc_1",
                title = "Société: Extension du réseau d'eau potable dans 150 villages du District des Savanes",
                category = "Société",
                summary = "Le Programme Social du Gouvernement (PSGouv) concrétise l'accès universel à l'eau potable pour plus de 300 000 habitants.",
                content = """
                    Korhogo, Côte d'Ivoire - Fin du calvaire pour de nombreuses familles rurales. L'inauguration du nouveau château d'eau de Korhogo et des forages solaires associés marque un tournant qualitatif pour les populations du Grand Nord.
                """.trimIndent(),
                source = "BBC Afrique",
                timeAgo = "Il y a 4 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 3,
                isTrending = false,
                originalUrl = "https://www.bbc.com/afrique/articles/societe-eau-potable-korhogo",
                keyQuote = "« L'accès à l'eau potable transforme directement la santé et la scolarisation des petites filles. »",
                sourceIconEmoji = "🎙️",
                tags = listOf("Société", "Eau Potable", "Korhogo", "Savanes", "PSGouv")
            ),
            NewsArticle(
                id = "art_san_1",
                title = "Santé: La Couverture Maladie Universelle (CMU) dépasse les 12 millions d'assurés en Côte d'Ivoire",
                category = "Santé",
                summary = "La distribution généralisée de la carte CMU dans les centres de santé et pharmacies agréées garantit des soins pris en charge à 70%.",
                content = """
                    Abidjan & Bouaké - La Caisse Nationale d'Assurance Maladie (CNAM) annonce le bilan annuel de la CMU. Les consultations médicales, ordonnances et actes chirurgicaux de base sont désormais couverts sur tout le territoire national.
                """.trimIndent(),
                source = "Jeune Afrique",
                timeAgo = "Il y a 5 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 4,
                isTrending = true,
                originalUrl = "https://www.jeuneafrique.com/articles/sante-cmu-cote-divoire-12-millions",
                keyQuote = "« La CMU est un pilier fondamental de la justice sociale et de la protection des familles. »",
                sourceIconEmoji = "🌍",
                tags = listOf("Santé", "CMU", "CNAM", "Assurance Maladie")
            ),
            NewsArticle(
                id = "art_edu_1",
                title = "Éducation: L'Université de San-Pedro inaugure sa faculté des sciences de la mer et de la logistique",
                category = "Éducation",
                summary = "Un pôle académique d'excellence formant les futurs cadres de l'économie bleue et du commerce maritime ouest-africain.",
                content = """
                    San-Pedro - La nouvelle université publique de San-Pedro a ouvert ses amphi-théâtres modernes. Dotée d'équipements scientifiques de pointe et de partenariats universitaires internationaux, elle accueille ses premiers doctorants et étudiants d'ingénierie.
                """.trimIndent(),
                source = "AIP",
                timeAgo = "Il y a 6 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 3,
                isTrending = false,
                originalUrl = "https://www.aip.ci/actu/université-san-pedro-faculte",
                keyQuote = "« Former notre jeunesse aux métiers maritimes est un atout stratégique pour le port de San-Pedro. »",
                sourceIconEmoji = "🏛️",
                tags = listOf("Éducation", "Université", "San-Pedro", "Jeunesse")
            ),
            NewsArticle(
                id = "art_tec_1",
                title = "Technologie: Lancement du Réseau 5G et de la Cité de l'Innovation Numérique à Grand-Bassam (VITIB)",
                category = "Technologie",
                summary = "Le parc technologique de Côte d'Ivoire renforce l'attractivité des datacenters et incubateurs technologiques d'Abidjan.",
                content = """
                    Grand-Bassam - Le Ministère de la Transition Numérique et de la Numérisation a inauguré la nouvelle phase d'extension du Village de l'Innovation Technologique et de la Biotechnologie (VITIB).
                """.trimIndent(),
                source = "Reuters",
                timeAgo = "Il y a 7 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 4,
                isTrending = true,
                originalUrl = "https://www.reuters.com/tech/ivory-coast-5g-vitib-innovation",
                keyQuote = "« La Côte d'Ivoire s'affirme comme le hub technologique incontournable de l'Afrique de l'Ouest. »",
                sourceIconEmoji = "📊",
                tags = listOf("Technologie", "5G", "VITIB", "Startups", "Grand-Bassam")
            ),
            NewsArticle(
                id = "art_env_1",
                title = "Environnement: Reboisement National – L'objectif de 3 millions d'arbres plantés atteint dans le parc de la Comoé",
                category = "Environnement",
                summary = "Mobilisation écologique citoyenne pour la préservation de la biodiversité et le maintien des microclimats agricoles.",
                content = """
                    Bouna, Côte d'Ivoire - Le Ministère des Eaux et Forêts se félicite du succès de l'opération 'Un Ivoirien, un Arbre'. Les parcs nationaux de la Comoé et de Taï bénéficient de corridors de restauration écologique renforcés.
                """.trimIndent(),
                source = "Fraternité Matin",
                timeAgo = "Il y a 8 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 3,
                isTrending = false,
                originalUrl = "https://www.fratmat.info/article/environnement/reboisement-parc-comoe",
                keyQuote = "« Protéger le couvert forestier est essentiel pour sécuriser notre pluviométrie et notre avenir agricole. »",
                sourceIconEmoji = "📰",
                tags = listOf("Environnement", "Forêt", "Comoé", "Taï", "Écologie")
            ),
            NewsArticle(
                id = "art_int_1",
                title = "International: Sommet ZLECAF à Abidjan – Signature du pacte d'harmonisation douanière des pays UEMOA",
                category = "International",
                summary = "La Côte d'Ivoire impulse l'intégration économique régionale avec la suppression progressive des barrières non tarifaires.",
                content = """
                    Abidjan Plateau - Les ministres du commerce des 8 pays membres de l'UEMOA se sont réunis au Sofitel Hôtel Ivoire d'Abidjan. Le nouvel accord simplifie les procédures douanières pour les PME exportatrices de produits agroalimentaires.
                """.trimIndent(),
                source = "Jeune Afrique",
                timeAgo = "Il y a 9 heures",
                publishedDate = "24 Juillet 2026",
                drawableRes = R.drawable.img_hero_abidjan,
                readTimeMinutes = 5,
                isTrending = false,
                originalUrl = "https://www.jeuneafrique.com/articles/zlecaf-uemoa-accord-abidjan",
                keyQuote = "« L'Afrique de l'Ouest franchit un pas décisif vers un marché commun fluide et compétitif. »",
                sourceIconEmoji = "🌍",
                tags = listOf("International", "ZLECAF", "UEMOA", "Commerce", "Abidjan")
            )
        )
    }

    // --- Weather in Major Ivorian Cities ---
    fun getIvoirienneWeather(): List<CityWeather> {
        val defaultWeekly = listOf(
            com.example.data.model.DailyForecast("Aujourd'hui", "24 Juil.", "Partiellement ensoleillé", "⛅", 25, 30, 20),
            com.example.data.model.DailyForecast("Samedi", "25 Juil.", "Soleil éclatant", "☀️", 24, 32, 10),
            com.example.data.model.DailyForecast("Dimanche", "26 Juil.", "Averses modérées", "🌦️", 23, 29, 60),
            com.example.data.model.DailyForecast("Lundi", "27 Juil.", "Belles éclaircies", "🌤️", 24, 30, 25),
            com.example.data.model.DailyForecast("Mardi", "28 Juil.", "Chaud & Ensoleillé", "☀️", 25, 33, 15),
            com.example.data.model.DailyForecast("Mercredi", "29 Juil.", "Passages nuageux", "⛅", 24, 31, 30),
            com.example.data.model.DailyForecast("Jeudi", "30 Juil.", "Orage tropical", "⛈️", 23, 28, 70)
        )

        return listOf(
            CityWeather(
                cityName = "Abidjan",
                region = "Lagunes (Capitale Économique)",
                tempCelsius = 29,
                condition = "Partiellement ensoleillé",
                humidityPercent = 82,
                windKmH = 14,
                windDirection = "S-O",
                feelsLikeCelsius = 31,
                rainRiskPercent = 20,
                minTemp = 25,
                maxTemp = 31,
                sunriseTime = "06:12",
                sunsetTime = "18:28",
                weeklyForecast = defaultWeekly
            ),
            CityWeather(
                cityName = "Yamoussoukro",
                region = "Bélier (Capitale Politique)",
                tempCelsius = 32,
                condition = "Soleil radieux",
                humidityPercent = 65,
                windKmH = 10,
                windDirection = "S-E",
                feelsLikeCelsius = 34,
                rainRiskPercent = 10,
                minTemp = 23,
                maxTemp = 33,
                sunriseTime = "06:15",
                sunsetTime = "18:32",
                weeklyForecast = listOf(
                    com.example.data.model.DailyForecast("Aujourd'hui", "24 Juil.", "Soleil radieux", "☀️", 23, 33, 10),
                    com.example.data.model.DailyForecast("Samedi", "25 Juil.", "Grand soleil", "☀️", 24, 34, 5),
                    com.example.data.model.DailyForecast("Dimanche", "26 Juil.", "Nuageux", "⛅", 23, 31, 25),
                    com.example.data.model.DailyForecast("Lundi", "27 Juil.", "Ensoleillé", "🌤️", 23, 32, 15),
                    com.example.data.model.DailyForecast("Mardi", "28 Juil.", "Chaud", "🔥", 25, 35, 10),
                    com.example.data.model.DailyForecast("Mercredi", "29 Juil.", "Averses éparses", "🌦️", 24, 30, 45),
                    com.example.data.model.DailyForecast("Jeudi", "30 Juil.", "Éclaircies", "⛅", 23, 31, 20)
                )
            ),
            CityWeather(
                cityName = "San-Pédro",
                region = "Bas-Sassandra (Littoral Sud-Ouest)",
                tempCelsius = 28,
                condition = "Averses tropicales",
                humidityPercent = 88,
                windKmH = 18,
                windDirection = "S",
                feelsLikeCelsius = 30,
                rainRiskPercent = 75,
                minTemp = 24,
                maxTemp = 29,
                sunriseTime = "06:18",
                sunsetTime = "18:34",
                weeklyForecast = listOf(
                    com.example.data.model.DailyForecast("Aujourd'hui", "24 Juil.", "Averses tropicales", "🌧️", 24, 29, 75),
                    com.example.data.model.DailyForecast("Samedi", "25 Juil.", "Pluie continue", "🌧️", 23, 28, 80),
                    com.example.data.model.DailyForecast("Dimanche", "26 Juil.", "Éclaircies maritimes", "🌤️", 24, 30, 30),
                    com.example.data.model.DailyForecast("Lundi", "27 Juil.", "Nuageux", "⛅", 24, 29, 40),
                    com.example.data.model.DailyForecast("Mardi", "28 Juil.", "Vent fort & pluie", "⛈️", 23, 27, 85),
                    com.example.data.model.DailyForecast("Mercredi", "29 Juil.", "Beau temps", "☀️", 25, 31, 15),
                    com.example.data.model.DailyForecast("Jeudi", "30 Juil.", "Averses légères", "🌦️", 24, 29, 50)
                )
            ),
            CityWeather(
                cityName = "Bouaké",
                region = "Vallée du Bandama (Centre)",
                tempCelsius = 31,
                condition = "Ciel dégagé",
                humidityPercent = 58,
                windKmH = 12,
                windDirection = "E",
                feelsLikeCelsius = 33,
                rainRiskPercent = 15,
                minTemp = 22,
                maxTemp = 34,
                sunriseTime = "06:14",
                sunsetTime = "18:30",
                weeklyForecast = defaultWeekly
            ),
            CityWeather(
                cityName = "Korhogo",
                region = "Savanes (Grand Nord)",
                tempCelsius = 35,
                condition = "Chaud & Sec (Harmattan)",
                humidityPercent = 42,
                windKmH = 16,
                windDirection = "N-E",
                feelsLikeCelsius = 37,
                rainRiskPercent = 5,
                minTemp = 21,
                maxTemp = 36,
                sunriseTime = "06:10",
                sunsetTime = "18:29",
                weeklyForecast = defaultWeekly
            ),
            CityWeather(
                cityName = "Man",
                region = "Dix-Huit Montagnes (Ouest)",
                tempCelsius = 27,
                condition = "Douce brise de montagne",
                humidityPercent = 78,
                windKmH = 9,
                windDirection = "O",
                feelsLikeCelsius = 28,
                rainRiskPercent = 35,
                minTemp = 20,
                maxTemp = 28,
                sunriseTime = "06:20",
                sunsetTime = "18:36",
                weeklyForecast = defaultWeekly
            ),
            CityWeather(
                cityName = "Daloa",
                region = "Haut-Sassandra (Centre-Ouest)",
                tempCelsius = 30,
                condition = "Temps agréable",
                humidityPercent = 70,
                windKmH = 11,
                windDirection = "S-O",
                feelsLikeCelsius = 32,
                rainRiskPercent = 25,
                minTemp = 23,
                maxTemp = 31,
                sunriseTime = "06:16",
                sunsetTime = "18:32",
                weeklyForecast = defaultWeekly
            ),
            CityWeather(
                cityName = "Grand-Bassam",
                region = "Sud-Comoé (Cité Historique)",
                tempCelsius = 28,
                condition = "Brise marine & Soleil",
                humidityPercent = 84,
                windKmH = 17,
                windDirection = "S",
                feelsLikeCelsius = 30,
                rainRiskPercent = 20,
                minTemp = 24,
                maxTemp = 29,
                sunriseTime = "06:11",
                sunsetTime = "18:27",
                weeklyForecast = defaultWeekly
            )
        )
    }

    // --- Currency Conversion ---
    fun getCurrencyRates(): List<CurrencyRate> {
        return listOf(
            CurrencyRate("Euro (Zone Euro)", "EUR", "€", 655.957, "🇪🇺"),
            CurrencyRate("Dollar Américain", "USD", "$", 608.25, "🇺🇸"),
            CurrencyRate("Livre Sterling", "GBP", "£", 778.40, "🇬🇧"),
            CurrencyRate("Dollar Canadien", "CAD", "C$", 448.10, "🇨🇦"),
            CurrencyRate("Yuan Chinois", "CNY", "¥", 83.90, "🇨🇳"),
            CurrencyRate("Naira Nigérian", "NGN", "₦", 0.42, "🇳🇬"),
            CurrencyRate("Cedi Ghanéen", "GHS", "GH₵", 40.50, "🇬🇭"),
            CurrencyRate("Franc Suisse", "CHF", "CHF", 685.30, "🇨🇭"),
            CurrencyRate("Yen Japonais", "JPY", "¥", 3.92, "🇯🇵"),
            CurrencyRate("Dirham Marocain", "MAD", "DH", 61.20, "🇲🇦")
        )
    }

    // --- Public Holidays in Côte d'Ivoire ---
    fun getPublicHolidays(): List<com.example.data.model.PublicHoliday> {
        return listOf(
            com.example.data.model.PublicHoliday("h_1", "Jour de l'An", "1er Janvier 2026", "Jeudi", "Premier jour de l'année civile.", "National", true),
            com.example.data.model.PublicHoliday("h_2", "Lundi de Pâques", "6 Avril 2026", "Lundi", "Fête chrétienne de la résurrection.", "Religieux", true),
            com.example.data.model.PublicHoliday("h_3", "Fête du Travail", "1er Mai 2026", "Vendredi", "Hommage aux travailleurs et dialogue social.", "National", true),
            com.example.data.model.PublicHoliday("h_4", "Fête de la Korité (Aïd el-Fitr)", "20 Mars 2026", "Vendredi", "Fin du mois sacré du Ramadan.", "Religieux", true),
            com.example.data.model.PublicHoliday("h_5", "Ascension", "14 Mai 2026", "Jeudi", "Célébration chrétienne 40 jours après Pâques.", "Religieux", true),
            com.example.data.model.PublicHoliday("h_6", "Lundi de Pentecôte", "25 Mai 2026", "Lundi", "Célébration du Saint-Esprit.", "Religieux", true),
            com.example.data.model.PublicHoliday("h_7", "Fête de la Tabaski (Aïd el-Kebir)", "27 Mai 2026", "Mercredi", "Grande fête du sacrifice islamique.", "Religieux", true),
            com.example.data.model.PublicHoliday("h_8", "Fête Nationale de la Côte d'Ivoire", "7 Août 2026", "Vendredi", "Commémoration de l'Indépendance de 1960.", "National", false),
            com.example.data.model.PublicHoliday("h_9", "Assomption", "15 Août 2026", "Samedi", "Célébration de la Sainte Vierge Marie.", "Religieux", false),
            com.example.data.model.PublicHoliday("h_10", "Le Maouloud (Naissance du Prophète)", "26 Août 2026", "Mercredi", "Célébration de la naissance du Prophète Mahomet.", "Religieux", false),
            com.example.data.model.PublicHoliday("h_11", "La Toussaint", "1er Novembre 2026", "Dimanche", "Fête de tous les saints.", "Religieux", false),
            com.example.data.model.PublicHoliday("h_12", "Journée Nationale de la Paix", "15 Novembre 2026", "Dimanche", "Journée dédiée au dialogue, à la cohésion et à la paix.", "National", false),
            com.example.data.model.PublicHoliday("h_13", "Fête de Noël", "25 Décembre 2026", "Vendredi", "Célébration de la Nativité du Christ.", "Religieux", false)
        )
    }

    // --- Emergency Services in Côte d'Ivoire ---
    fun getEmergencyContacts(): List<com.example.data.model.EmergencyContact> {
        return listOf(
            com.example.data.model.EmergencyContact("em_1", "SAMU (Service d'Aide Médicale Urgente)", "185", "27 22 44 53 53", "🚑", "Urgences médicales, ambulances & réanimation", "Santé"),
            com.example.data.model.EmergencyContact("em_2", "Sapeurs-Pompiers Militaires (GSPM)", "180", "27 20 37 15 15", "🚒", "Incendies, accidents de la route et secours aux personnes", "Secours"),
            com.example.data.model.EmergencyContact("em_3", "Police Secours Abidjan & National", "170 / 111", "27 20 22 20 30", "🚓", "Assistance immédiate, vols, agressions et sécurité", "Police & Armée"),
            com.example.data.model.EmergencyContact("em_4", "Gendarmerie Nationale Commandement", "145", "27 20 21 00 22", "👮", "Sécurité routière, rurale et enquêtes judiciaire", "Police & Armée"),
            com.example.data.model.EmergencyContact("em_5", "CIE Dépannage Électricité", "178", "27 21 21 21 21", "⚡", "Coupure de courant, câbles dangereux, pannes de réseau", "Utilité Publique"),
            com.example.data.model.EmergencyContact("em_6", "SODECI Dépannage Eau Potable", "175", "27 21 23 23 23", "💧", "Fuites d'eau majeures, coupure d'eau et réseau sanitaire", "Utilité Publique"),
            com.example.data.model.EmergencyContact("em_7", "Centre Anti-Poison Abidjan CHU", "185", "27 22 44 44 44", "🧪", "Intoxications alimentaires, morsures de serpents, produits chimiques", "Santé"),
            com.example.data.model.EmergencyContact("em_8", "SOS Médecins Côte d'Ivoire", "185", "27 22 44 51 00", "🏥", "Consultation médicale urgente à domicile 24h/24", "Santé")
        )
    }

    // --- Live Radio Streams ---
    fun getRadioStations(): List<RadioStation> {
        return listOf(
            RadioStation(
                id = "rad_1",
                name = "RTI Radio Côte d'Ivoire",
                frequency = "88.0 FM",
                streamUrl = "https://rfimonde.ice.infomaniak.ch/rfimonde-96k.mp3",
                slogan = "La voix officielle de la nation ivoirienne",
                genre = "Information, Actualité & Culture",
                isLive = true
            ),
            RadioStation(
                id = "rad_2",
                name = "Fréquence 2",
                frequency = "92.0 FM",
                streamUrl = "https://vibe.ice.infomaniak.ch/vibe-128.mp3",
                slogan = "La radio de la jeunesse et de la musique d'Abidjan",
                genre = "Zouglou, Coupe-Décalé & Afrobeats",
                isLive = true
            ),
            RadioStation(
                id = "rad_3",
                name = "Radio Nostalgie Abidjan",
                frequency = "101.1 FM",
                streamUrl = "https://nostalgie.ice.infomaniak.ch/nostalgie-128.mp3",
                slogan = "Les plus grands hits d'hier et d'aujourd'hui",
                genre = "Hits Internationaux & Variétés",
                isLive = true
            ),
            RadioStation(
                id = "rad_4",
                name = "Radio Jam Abidjan",
                frequency = "99.3 FM",
                streamUrl = "https://tracefm.ice.infomaniak.ch/tracefm-128.mp3",
                slogan = "100% Hits en Côte d'Ivoire",
                genre = "Urban, Rap Ivoire & Afropop",
                isLive = true
            ),
            RadioStation(
                id = "rad_5",
                name = "Vibe Radio Abidjan",
                frequency = "98.6 FM",
                streamUrl = "https://vibe.ice.infomaniak.ch/vibe-128.mp3",
                slogan = "Le son d'Abidjan en direct",
                genre = "Pop Urbaine & R&B",
                isLive = true
            ),
            RadioStation(
                id = "rad_6",
                name = "Radio Al Bayane",
                frequency = "98.0 FM",
                streamUrl = "https://albayane.ice.infomaniak.ch/albayane-128.mp3",
                slogan = "Spiritualité, Éducation et Paix en Côte d'Ivoire",
                genre = "Spiritualité & Culture",
                isLive = true
            ),
            RadioStation(
                id = "rad_7",
                name = "Radio Espoir",
                frequency = "102.8 FM",
                streamUrl = "https://albayane.ice.infomaniak.ch/albayane-128.mp3",
                slogan = "La voix catholique au cœur d'Abidjan",
                genre = "Spiritualité, Méditation & Foi",
                isLive = true
            ),
            RadioStation(
                id = "rad_8",
                name = "Trace FM Abidjan",
                frequency = "95.0 FM",
                streamUrl = "https://tracefm.ice.infomaniak.ch/tracefm-128.mp3",
                slogan = "We Love Afro Music",
                genre = "Afrobeats, Amapiano & Rap",
                isLive = true
            ),
            RadioStation(
                id = "rad_9",
                name = "RFI Afrique",
                frequency = "90.0 FM",
                streamUrl = "https://rfimonde.ice.infomaniak.ch/rfimonde-96k.mp3",
                slogan = "L'actualité africaine et internationale en direct",
                genre = "Actualité & Débats",
                isLive = true
            ),
            RadioStation(
                id = "rad_10",
                name = "Africa Radio",
                frequency = "107.5 FM",
                streamUrl = "https://africaradio.ice.infomaniak.ch/africaradio-128.mp3",
                slogan = "La musique et la voix de l'Afrique",
                genre = "Musiques Africaines & Culture",
                isLive = true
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
}
