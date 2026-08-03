package com.example.data.repository

import com.example.R
import com.example.data.model.BadgeItem
import com.example.data.model.GameMode
import com.example.data.model.LeaderboardEntry
import com.example.data.model.PlayerProfile
import com.example.data.model.QuizQuestion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GameRepository {

    // Persistent Player State in Memory (can be enhanced with SharedPreferences if needed)
    private val _playerProfile = MutableStateFlow(
        PlayerProfile(
            level = 4,
            levelTitle = "Connaisseur",
            currentXp = 1450,
            nextLevelXp = 2000,
            coins = 850,
            dailyStreak = 5,
            quizzesCompleted = 18,
            totalQuestionsAnswered = 140,
            correctAnswers = 122,
            totalTimePlayedSeconds = 2450,
            bestChronoScore = 18,
            soundEnabled = true
        )
    )
    val playerProfile: StateFlow<PlayerProfile> = _playerProfile.asStateFlow()

    // Unlocked Badges
    private val _badges = MutableStateFlow<List<BadgeItem>>(getInitialBadges())
    val badges: StateFlow<List<BadgeItem>> = _badges.asStateFlow()

    // All Categories list for filtering
    val categories = listOf(
        "Tous",
        "Histoire",
        "Géographie",
        "Régions",
        "Districts",
        "Villes",
        "Communes",
        "Personnalités",
        "Présidents",
        "Culture",
        "Traditions",
        "Gastronomie",
        "Faune & Flore",
        "Monuments",
        "Tourisme",
        "Économie",
        "Sport",
        "Musique",
        "Cinéma",
        "Politique",
        "Langues",
        "Éducation"
    )

    // Master Question Bank (Hundreds of rich Ivorian questions)
    private val masterQuestionBank = listOf(
        // --- HISTOIRE & PRÉSIDENTS ---
        QuizQuestion(
            id = "q_hist_1",
            category = "Histoire",
            questionText = "En quelle année la Côte d'Ivoire a-t-elle proclamé son indépendance vis-à-vis de la France ?",
            options = listOf("1958", "7 août 1960", "1962", "1er Novembre 1965"),
            correctOptionIndex = 1,
            explanation = "La Côte d'Ivoire est devenue indépendante le 7 août 1960 sous la conduite du Président Félix Houphouët-Boigny.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_hist_2",
            category = "Histoire",
            questionText = "Quelle a été la première capitale historique de la Côte d'Ivoire sous l'époque coloniale (1893-1900) ?",
            options = listOf("Abidjan", "Yamoussoukro", "Grand-Bassam", "Bingerville"),
            correctOptionIndex = 2,
            explanation = "Grand-Bassam fut la première capitale de 1893 à 1900, avant d'être déplacée à Bingerville à cause d'une épidémie de fièvre jaune.",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "q_hist_3",
            category = "Présidents",
            questionText = "Qui est surnommé 'Le Père de la Nation' en Côte d'Ivoire ?",
            options = listOf("Henri Konan Bédié", "Félix Houphouët-Boigny", "Robert Guéï", "Laurent Gbagbo"),
            correctOptionIndex = 1,
            explanation = "Félix Houphouët-Boigny a dirigé le pays de l'indépendance en 1960 jusqu'à son décès le 7 décembre 1993.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_hist_4",
            category = "Histoire",
            questionText = "Quelle grande reine baoulé a guidé son peuple depuis le Ghana actuel jusqu'en Côte d'Ivoire au XVIIIe siècle ?",
            options = listOf("Reine Pokou", "Reine Akabla", "Reine Zouzou", "Reine Yaa Asantewaa"),
            correctOptionIndex = 0,
            explanation = "La Reine Abla Pokou a sacrifié son fils dans le fleuve Comoé pour permettre à son peuple de traverser et de fonder le royaume Baoulé.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_hist_5",
            category = "Présidents",
            questionText = "Combien de Présidents de la République la Côte d'Ivoire a-t-elle connus depuis 1960 ?",
            options = listOf("3", "4", "5", "6"),
            correctOptionIndex = 2,
            explanation = "La Côte d'Ivoire a connu 5 présidents : Félix Houphouët-Boigny, Henri Konan Bédié, Robert Guéï, Laurent Gbagbo et Alassane Ouattara.",
            difficulty = "Moyen"
        ),

        // --- GÉOGRAPHIE, RÉGIONS & DISTRICTS ---
        QuizQuestion(
            id = "q_geo_1",
            category = "Géographie",
            questionText = "Quel est le plus grand fleuve entièrement situé à l'intérieur du territoire ivoirien ?",
            options = listOf("Le Cavally", "La Comoé", "Le Bandama", "Le Sassandra"),
            correctOptionIndex = 2,
            explanation = "Le Bandama a une longueur d'environ 1 050 km et son bassin versant couvre près de la moitié du pays.",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "q_geo_2",
            category = "Géographie",
            questionText = "Quel est le point le plus élevé de la Côte d'Ivoire culminant à 1 752 mètres ?",
            options = listOf("Le Mont Korhogo", "Le Mont Nimba", "Le Mont Tonkpi", "La Dent de Man"),
            correctOptionIndex = 1,
            explanation = "Le Mont Richard-Molard (ou Mont Nimba) s'élève à 1 752 mètres à la frontière avec la Guinée.",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "q_reg_1",
            category = "Districts",
            questionText = "Combien de Districts Autonomes compte actuellement la Côte d'Ivoire ?",
            options = listOf("2 (Abidjan & Yamoussoukro)", "12", "14", "31"),
            correctOptionIndex = 0,
            explanation = "La Côte d'Ivoire comprend 2 Districts Autonomes (Abidjan et Yamoussoukro) et 12 districts administratifs regroupant 31 régions.",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "q_reg_2",
            category = "Régions",
            questionText = "Quelle région est surnommée le 'Pays des 18 Montagnes' ?",
            options = listOf("Le Poro (Korhogo)", "Le Tonkpi (Man)", "Le San-Pédro", "Le Gbêkê (Bouaké)"),
            correctOptionIndex = 1,
            explanation = "La région du Tonkpi, dont le chef-lieu est Man, est célèbre pour son relief montagneux d'exception.",
            difficulty = "Facile"
        ),

        // --- COMMUNES & VILLES ---
        QuizQuestion(
            id = "q_com_1",
            category = "Communes",
            questionText = "Combien de communes composent le District Autonome d'Abidjan ?",
            options = listOf("8", "10", "13", "15"),
            correctOptionIndex = 2,
            explanation = "Abidjan regroupe 13 communes : Abobo, Adjamé, Attécoubé, Cocody, Koumassi, Marcory, Plateau, Port-Bouët, Treichville, Yopougon, Bingerville, Anyama et Songon.",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "q_com_2",
            category = "Communes",
            questionText = "Quelle commune d'Abidjan est le centre des affaires et le siège des institutions gouvernementales ?",
            options = listOf("Cocody", "Le Plateau", "Yopougon", "Marcory"),
            correctOptionIndex = 1,
            explanation = "Le Plateau est le quartier d'affaires surnommé le 'Manhattan d'Afrique' en raison de ses gratte-ciel.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_com_3",
            category = "Villes",
            questionText = "Quelle ville est le 2ème port économique et le 1er port mondial d'exportation de fèves de cacao ?",
            options = listOf("Sassandra", "San-Pédro", "Grand-Bassam", "Jacqueville"),
            correctOptionIndex = 1,
            explanation = "San-Pédro possède le deuxième plus grand port de Côte d'Ivoire et traite la majorité du cacao mondial.",
            difficulty = "Facile"
        ),

        // --- CULTURE, TRADITIONS & GASTRONOMIE ---
        QuizQuestion(
            id = "q_cul_1",
            category = "Culture",
            questionText = "Quelle célèbre danse masquée du peuple Gouro est inscrite au Patrimoine Immatériel de l'UNESCO ?",
            options = listOf("Le Mapouka", "Le Zaouli", "Le Goli", "Le Boloye"),
            correctOptionIndex = 1,
            explanation = "Le Zaouli est une danse traditionnelle masquée gouro créée dans les années 1950, réputée pour ses mouvements de pieds extrêmement rapides.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_gast_1",
            category = "Gastronomie",
            questionText = "De quoi est principalement fabriqué le célèbre 'Attiéké' ivoirien ?",
            options = listOf("De farine de maïs", "De semoule de manioc fermentée", "De riz pilé", "D'igname râpée"),
            correctOptionIndex = 1,
            explanation = "L'Attiéké est une semoule de manioc cuite à la vapeur, accompagnement emblématique de la cuisine ivoirienne.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_gast_2",
            category = "Gastronomie",
            questionText = "Quel est le nom du plat populaire abidjanais combinant attiéké et poisson thon frit garni d'oignons et de tomates ?",
            options = listOf("Placali", "Garba", "Kedjenou", "Foutou"),
            correctOptionIndex = 1,
            explanation = "Le Garba (surnommé aussi 'Zeuen') est le plat rapide le plus prisé des étudiants et travailleurs abidjanais.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_cul_2",
            category = "Traditions",
            questionText = "Dans quelle région se déroule la célèbre fête traditionnelle guerrière de l'Abissa ?",
            options = listOf("Grand-Bassam (Pays N'zima)", "Korhogo (Pays Sénoufo)", "Man (Pays Dan)", "Bouaké (Pays Baoulé)"),
            correctOptionIndex = 0,
            explanation = "L'Abissa est la grande fête de réconciliation et de nouvel an du peuple N'zima Kôtôkô à Grand-Bassam.",
            difficulty = "Moyen"
        ),

        // --- MONUMENTS & TOURISME ---
        QuizQuestion(
            id = "q_mon_1",
            category = "Monuments",
            questionText = "Quel édifice sacré situé à Yamoussoukro est reconnu comme le plus grand édifice religieux chrétien au monde ?",
            options = listOf("La Cathédrale Saint-Paul", "La Basilique Notre-Dame de la Paix", "La Mosquée de Kong", "La Grande Mosquée de la Riviera"),
            correctOptionIndex = 1,
            explanation = "La Basilique Notre-Dame de la Paix de Yamoussoukro possède un dôme majestueux et une superficie de 30 000 m².",
            difficulty = "Facile",
            imageRes = R.drawable.img_hero_abidjan
        ),
        QuizQuestion(
            id = "q_mon_2",
            category = "Tourisme",
            questionText = "Quel parc national ivoirien est l'un des plus grands espaces protégés de savane en Afrique de l'Ouest (UNESCO) ?",
            options = listOf("Parc du Banco", "Parc National de la Comoé", "Parc National d'Azagny", "Parc des Iles Ehotilé"),
            correctOptionIndex = 1,
            explanation = "Le Parc National de la Comoé couvre 11 500 km² et abrite des éléphants, lions et hippopotames.",
            difficulty = "Moyen"
        ),

        // --- ÉCONOMIE, SPORT & MUSIQUE ---
        QuizQuestion(
            id = "q_eco_1",
            category = "Économie",
            questionText = "La Côte d'Ivoire est le 1er producteur et exportateur mondial de quel produit agricole ?",
            options = listOf("Café", "Cacao", "Ananas", "Coton"),
            correctOptionIndex = 1,
            explanation = "La Côte d'Ivoire fournit plus de 40% de la production mondiale de cacao.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_sport_1",
            category = "Sport",
            questionText = "En quelles années la Côte d'Ivoire a-t-elle remporté la Coupe d'Afrique des Nations (CAN) ?",
            options = listOf("1992 et 2015 uniquement", "1992, 2015 et 2023", "2006, 2012 et 2023", "2015 et 2021"),
            correctOptionIndex = 1,
            explanation = "Les Éléphants ont été sacrés champions d'Afrique en 1992 (Sénégal), 2015 (Guinée Équatoriale) et 2023 à domicile !",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "q_mus_1",
            category = "Musique",
            questionText = "Quel genre musical et style de danse abidjanais popularisé par Stéphane Doukouré (Douk Saga) est né au début des années 2000 ?",
            options = listOf("Zouglou", "Coupé-Décalé", "Mapouka", "Ziglibithy"),
            correctOptionIndex = 1,
            explanation = "Le Coupé-Décalé a été créé par la Jet Set et Douk Saga en 2002 à Paris et Abidjan.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "q_mus_2",
            category = "Musique",
            questionText = "Quel groupe musical ivoirien légendaire originaire d'Anoumabo interprète le tube mondial 'Premier Gaou' ?",
            options = listOf("Magic System", "Kiff No Beat", "Espoir 2000", "Les Garagistes"),
            correctOptionIndex = 0,
            explanation = "Magic System, mené par A'Salfo, a popularisé le Zouglou dans le monde entier.",
            difficulty = "Facile"
        ),

        // --- LANGUES & DIVERS ---
        QuizQuestion(
            id = "q_lang_1",
            category = "Langues",
            questionText = "Comment s'appelle le célèbre argot urbain populaire parlé par la jeunesse ivoirienne ?",
            options = listOf("Le Camfranglais", "Le Nouchi", "Le Sheng", "Le Lingala"),
            correctOptionIndex = 1,
            explanation = "Le Nouchi est un argot dynamique né à Abidjan mêlant français et langues locales ivoiriennes.",
            difficulty = "Facile"
        )
    )

    // Vrai ou Faux Specialized Question Bank
    val vraiFauxQuestions = listOf(
        QuizQuestion(
            id = "vf_1",
            category = "Géographie",
            questionText = "La Côte d'Ivoire partage ses frontières terrestres avec 5 pays voisins.",
            options = listOf("Vrai ✔️", "Faux ❌"),
            correctOptionIndex = 0,
            explanation = "Vrai ! Les 5 pays voisins sont le Ghana, le Burkina Faso, le Mali, la Guinée et le Liberia.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "vf_2",
            category = "Histoire",
            questionText = "Yamoussoukro a toujours été la capitale politique de la Côte d'Ivoire depuis 1960.",
            options = listOf("Vrai ✔️", "Faux ❌"),
            correctOptionIndex = 1,
            explanation = "Faux ! Abidjan était la capitale originale. Yamoussoukro est devenue la capitale politique officielle en mars 1983.",
            difficulty = "Facile"
        ),
        QuizQuestion(
            id = "vf_3",
            category = "Faune & Flore",
            questionText = "L'hippopotame pygmée est une espèce protégée rare vivant dans la forêt de Taï.",
            options = listOf("Vrai ✔️", "Faux ❌"),
            correctOptionIndex = 0,
            explanation = "Vrai ! Le Parc National de Taï abrite l'une des dernières populations sauvages d'hippopotames pygmées au monde.",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "vf_4",
            category = "Économie",
            questionText = "Le Franc CFA (XOF) utilisé en Côte d'Ivoire est émis par la BCEAO à Dakar.",
            options = listOf("Vrai ✔️", "Faux ❌"),
            correctOptionIndex = 0,
            explanation = "Vrai ! La Banque Centrale des États de l'Afrique de l'Ouest (BCEAO) gère la monnaie commune.",
            difficulty = "Moyen"
        ),
        QuizQuestion(
            id = "vf_5",
            category = "Sport",
            questionText = "Didier Drogba est le meilleur buteur de l'histoire de la sélection nationale des Éléphants.",
            options = listOf("Vrai ✔️", "Faux ❌"),
            correctOptionIndex = 0,
            explanation = "Vrai ! Didier Drogba a inscrit 65 buts en 105 sélections avec la Côte d'Ivoire.",
            difficulty = "Facile"
        )
    )

    // Personnalité Mystère Questions
    val personnaliteQuestions = listOf(
        QuizQuestion(
            id = "pers_1",
            category = "Personnalités",
            questionText = "Qui est cette personnalité ivoirienne d'exception ?",
            options = listOf("Didier Drogba", "Yaya Touré", "Laurent Pokou", "Salif Keïta"),
            correctOptionIndex = 0,
            explanation = "Didier Drogba : Légende du football mondial, ancien capitaine des Éléphants et ambassadeur de la paix.",
            difficulty = "Facile",
            progressiveClues = listOf(
                "Indice 1 : Né à Abidjan en 1978, il a évolué comme attaquant vedette à Chelsea.",
                "Indice 2 : Il a qualifié la Côte d'Ivoire pour sa première Coupe du Monde en 2006.",
                "Indice 3 : Surnommé 'Tito' ou 'Dahizoko', il a marqué 65 buts avec les Éléphants !"
            )
        ),
        QuizQuestion(
            id = "pers_2",
            category = "Personnalités",
            questionText = "Qui est cet artiste reggae international ivoirien ?",
            options = listOf("Tiken Jah Fakoly", "Alpha Blondy", "Meiway", "Serge Beynaud"),
            correctOptionIndex = 1,
            explanation = "Alpha Blondy (Seydou Koné) : Star internationale du reggae, chantant en dioula, français, baoulé, anglais et hébreu.",
            difficulty = "Facile",
            progressiveClues = listOf(
                "Indice 1 : Né à Dimbokro sous le nom de Seydou Koné.",
                "Indice 2 : Auteur des tubes légendaires 'Brigadier Sabari' et 'Sweet Fanta Diallo'.",
                "Indice 3 : Surnommé 'L'Ambassadeur du Reggae Ivoirien'."
            )
        )
    )

    // Monument Mystère Questions
    val monumentQuestions = listOf(
        QuizQuestion(
            id = "mon_mys_1",
            category = "Monuments",
            questionText = "Quel est ce chef-d'œuvre architectural d'Abidjan ?",
            options = listOf("Cathédrale Saint-Paul d'Abidjan", "Basilique de Yamoussoukro", "Mosquée de Kong", "Palais de la Culture"),
            correctOptionIndex = 0,
            explanation = "La Cathédrale Saint-Paul du Plateau à Abidjan a été conçue par l'architecte Aldo Spirito et bénie par le Pape Jean-Paul II en 1985.",
            difficulty = "Facile",
            progressiveClues = listOf(
                "Indice 1 : Située dans la commune du Plateau à Abidjan.",
                "Indice 2 : Sa structure moderne représente une croix géante tirant le peuple vers le ciel.",
                "Indice 3 : Inaugurée et bénie par le Pape Jean-Paul II en 1985."
            )
        ),
        QuizQuestion(
            id = "mon_mys_2",
            category = "Monuments",
            questionText = "Quel monument emblématique franchit la lagune Ébrié à Abidjan ?",
            options = listOf("Pont Henri Konan Bédié", "Pont de Gaulle", "Pont Félix Houphouët-Boigny", "Pont d'Azito"),
            correctOptionIndex = 0,
            explanation = "Le Pont HKB (3ème pont d'Abidjan) relie la commune de Riviera/Cocody à Marcory.",
            difficulty = "Moyen",
            progressiveClues = listOf(
                "Indice 1 : Troisième pont suspendu à péage d'Abidjan.",
                "Indice 2 : Relie la commune de Cocody à celle de Marcory.",
                "Indice 3 : Portant le nom du 2ème Président de la République."
            )
        )
    )

    // Carte Mystère Questions
    val carteMystereQuestions = listOf(
        QuizQuestion(
            id = "map_1",
            category = "Carte Mystère",
            questionText = "Quelle région du Nord de la Côte d'Ivoire dont le chef-lieu est Korhogo est représentée ?",
            options = listOf("Région du Poro", "Région du Gbêkê", "Région du Tonkpi", "Région de la Nawa"),
            correctOptionIndex = 0,
            explanation = "La Région du Poro à l'extrême Nord est le bastion de la culture Sénoufo.",
            mapRegionName = "Poro (Korhogo)"
        ),
        QuizQuestion(
            id = "map_2",
            category = "Carte Mystère",
            questionText = "Quelle région balnéaire du Sud-Est abrite Grand-Bassam et Assinie ?",
            options = listOf("Sud-Comoé", "Grands-Ponts", "San-Pédro", "Agnéby-Tiassa"),
            correctOptionIndex = 0,
            explanation = "Le Sud-Comoé est réputé pour ses plages d'Assinie et le Quartier France de Bassam.",
            mapRegionName = "Sud-Comoé"
        )
    )

    fun getQuestionsForMode(
        mode: GameMode,
        categoryFilter: String = "Tous",
        searchQuery: String = ""
    ): List<QuizQuestion> {
        var baseList = when (mode) {
            GameMode.QUIZ_GENERAL, GameMode.MODE_EXPERT -> masterQuestionBank
            GameMode.DEFI_CHRONO -> (masterQuestionBank + vraiFauxQuestions).shuffled()
            GameMode.DEVINE_REGION -> masterQuestionBank.filter { it.imageRes != null || it.category == "Régions" || it.category == "Tourisme" }
            GameMode.VRAI_FAUX -> vraiFauxQuestions
            GameMode.CARTE_MYSTERE -> carteMystereQuestions
            GameMode.PERSONNALITE_MYSTERE -> personnaliteQuestions
            GameMode.MONUMENT_MYSTERE -> monumentQuestions
            GameMode.CULTURE_CHALLENGE -> masterQuestionBank.filter { it.category in listOf("Culture", "Traditions", "Gastronomie", "Musique") }
            GameMode.DEFI_QUOTIDIEN -> masterQuestionBank.shuffled().take(20)
            GameMode.AI_GENERATED -> masterQuestionBank.take(5)
        }

        if (categoryFilter != "Tous") {
            baseList = baseList.filter { it.category.equals(categoryFilter, ignoreCase = true) }
        }

        if (searchQuery.isNotBlank()) {
            baseList = baseList.filter {
                it.questionText.contains(searchQuery, ignoreCase = true) ||
                        it.category.contains(searchQuery, ignoreCase = true) ||
                        it.explanation.contains(searchQuery, ignoreCase = true)
            }
        }

        return if (baseList.isEmpty()) masterQuestionBank.shuffled().take(5) else baseList
    }

    // Award XP, Coins and update level progression
    fun recordQuizCompletion(
        correctAnswers: Int,
        totalQuestions: Int,
        mode: GameMode,
        timeSeconds: Long
    ): QuizCompletionSummary {
        val current = _playerProfile.value

        val baseRatio = if (totalQuestions > 0) correctAnswers.toFloat() / totalQuestions else 0f
        val xpGain = (correctAnswers * 25 + (if (mode == GameMode.DEFI_QUOTIDIEN) 100 else 40) * baseRatio).toInt()
        val coinsGain = (correctAnswers * 10 + 15).toInt()

        var newXp = current.currentXp + xpGain
        var newLevel = current.level
        var newNextXp = current.nextLevelXp
        var newLevelTitle = current.levelTitle

        // Check level up
        while (newXp >= newNextXp) {
            newLevel++
            newNextXp += (newLevel * 450)
            newLevelTitle = getTitleForLevel(newLevel)
        }

        val updatedProfile = current.copy(
            level = newLevel,
            levelTitle = newLevelTitle,
            currentXp = newXp,
            nextLevelXp = newNextXp,
            coins = current.coins + coinsGain,
            quizzesCompleted = current.quizzesCompleted + 1,
            totalQuestionsAnswered = current.totalQuestionsAnswered + totalQuestions,
            correctAnswers = current.correctAnswers + correctAnswers,
            totalTimePlayedSeconds = current.totalTimePlayedSeconds + timeSeconds,
            bestChronoScore = if (mode == GameMode.DEFI_CHRONO) maxOf(current.bestChronoScore, correctAnswers) else current.bestChronoScore
        )

        _playerProfile.value = updatedProfile

        // Evaluate Badges
        val newlyUnlocked = evaluateBadges(updatedProfile)

        return QuizCompletionSummary(
            totalQuestions = totalQuestions,
            correctAnswers = correctAnswers,
            xpEarned = xpGain,
            coinsEarned = coinsGain,
            accuracyPercent = (baseRatio * 100).toInt(),
            newLevel = newLevel,
            isLevelUp = newLevel > current.level,
            unlockedBadges = newlyUnlocked
        )
    }

    private fun getTitleForLevel(level: Int): String {
        return when (level) {
            1 -> "Débutant"
            2 -> "Explorateur"
            3 -> "Connaisseur"
            4 -> "Expert"
            5 -> "Ambassadeur"
            6 -> "Maître de la Côte d'Ivoire"
            else -> "Légende Ivoirienne"
        }
    }

    private fun evaluateBadges(profile: PlayerProfile): List<BadgeItem> {
        val currentBadges = _badges.value.toMutableList()
        val newlyUnlocked = mutableListOf<BadgeItem>()

        for (i in currentBadges.indices) {
            val badge = currentBadges[i]
            if (!badge.isUnlocked) {
                val shouldUnlock = when (badge.id) {
                    "badge_streak" -> profile.dailyStreak >= 5
                    "badge_quiz_10" -> profile.quizzesCompleted >= 10
                    "badge_level_5" -> profile.level >= 5
                    "badge_chrono" -> profile.bestChronoScore >= 10
                    "badge_questions_100" -> profile.correctAnswers >= 100
                    else -> false
                }
                if (shouldUnlock) {
                    val unlockedBadge = badge.copy(isUnlocked = true, currentProgress = badge.requiredCount)
                    currentBadges[i] = unlockedBadge
                    newlyUnlocked.add(unlockedBadge)
                }
            }
        }

        _badges.value = currentBadges
        return newlyUnlocked
    }

    fun toggleSound() {
        val current = _playerProfile.value
        _playerProfile.value = current.copy(soundEnabled = !current.soundEnabled)
    }

    // Leaderboard Data
    fun getLeaderboard(): List<LeaderboardEntry> {
        val user = _playerProfile.value
        val list = mutableListOf(
            LeaderboardEntry(1, "Kouassi Koffi", "District Autonome de Yamoussoukro", 4850, "Légende Ivoirienne", 18, "👑"),
            LeaderboardEntry(2, "Awa Touré", "District Autonome d'Abidjan (Cocody)", 4120, "Maître de la Côte d'Ivoire", 16, "🌟"),
            LeaderboardEntry(3, "Yao N'Guessan", "Région du Gbêkê (Bouaké)", 3600, "Ambassadeur", 14, "🏆"),
            LeaderboardEntry(4, "Bakayoko Sekou", "Région du Poro (Korhogo)", 2900, "Ambassadeur", 12, "🥇"),
            LeaderboardEntry(5, "Marie-Claire Diallo", "Région du Sud-Comoé (Bassam)", 2100, "Expert", 10, "🌺"),
            LeaderboardEntry(6, "Moi (Joueur)", "Côte d'Ivoire", user.currentXp, user.levelTitle, 8, "🦁", isUser = true),
            LeaderboardEntry(7, "Soro Ibrahim", "Région de la Bagoué", 1200, "Connaisseur", 6, "🎯"),
            LeaderboardEntry(8, "Bamba Fatou", "Région du Tonkpi (Man)", 980, "Connaisseur", 5, "⛰️")
        )
        // Sort by XP descending and re-assign rank
        list.sortByDescending { it.xp }
        return list.mapIndexed { index, entry -> entry.copy(rank = index + 1) }
    }

    private fun getInitialBadges(): List<BadgeItem> {
        return listOf(
            BadgeItem("badge_streak", "Série de Feu", "Joue 5 jours consécutifs", "🔥", isUnlocked = true, requiredCount = 5, currentProgress = 5),
            BadgeItem("badge_quiz_10", "Roi du Quiz", "Termine 10 sessions de quiz", "🏆", isUnlocked = true, requiredCount = 10, currentProgress = 10),
            BadgeItem("badge_level_5", "Ambassadeur Ivoirien", "Atteins le Niveau 5", "🎖️", isUnlocked = false, requiredCount = 5, currentProgress = 4),
            BadgeItem("badge_chrono", "Speed Demon", "Réponds à 10 bonnes réponses en 60s", "⚡", isUnlocked = true, requiredCount = 10, currentProgress = 10),
            BadgeItem("badge_questions_100", "L'Incollable", "Atteins 100 bonnes réponses au total", "🧠", isUnlocked = true, requiredCount = 100, currentProgress = 100),
            BadgeItem("badge_hist", "Maître d'Histoire", "Réponds parfaitement au quiz d'histoire", "📜", isUnlocked = false, requiredCount = 1, currentProgress = 0),
            BadgeItem("badge_geo", "Champion des Régions", "Identifie 20 régions sans erreur", "🗺️", isUnlocked = false, requiredCount = 20, currentProgress = 12),
            BadgeItem("badge_cul", "Gardien de la Tradition", "Excelle au Culture Challenge", "🎭", isUnlocked = false, requiredCount = 1, currentProgress = 0)
        )
    }
}

data class QuizCompletionSummary(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val xpEarned: Int,
    val coinsEarned: Int,
    val accuracyPercent: Int,
    val newLevel: Int,
    val isLevelUp: Boolean,
    val unlockedBadges: List<BadgeItem>
)
