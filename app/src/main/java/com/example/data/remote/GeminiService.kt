package com.example.data.remote

import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

// Moshi Data Models for Gemini API
data class GeminiPart(
    val text: String? = null
)

data class GeminiContent(
    val parts: List<GeminiPart>,
    val role: String? = null
)

data class GeminiSystemInstruction(
    val parts: List<GeminiPart>
)

data class GeminiGenerationConfig(
    val temperature: Float? = 0.7f,
    val topP: Float? = 0.95f
)

data class GeminiGoogleSearchTool(
    val googleSearch: Map<String, String> = emptyMap()
)

data class GeminiRequest(
    val contents: List<GeminiContent>,
    val systemInstruction: GeminiSystemInstruction? = null,
    val generationConfig: GeminiGenerationConfig? = null,
    val tools: List<GeminiGoogleSearchTool>? = null
)

data class GroundingWeb(
    val uri: String? = null,
    val title: String? = null
)

data class GroundingChunk(
    val web: GroundingWeb? = null
)

data class GroundingMetadata(
    val webSearchQueries: List<String>? = null,
    val groundingChunks: List<GroundingChunk>? = null
)

data class GeminiCandidate(
    val content: GeminiContent?,
    val groundingMetadata: GroundingMetadata? = null
)

data class GeminiResponse(
    val candidates: List<GeminiCandidate>?
)

data class GnanhiSource(
    val title: String,
    val url: String
)

data class GnanhiAiResult(
    val text: String,
    val sources: List<GnanhiSource> = emptyList()
)

interface GeminiApi {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

object GeminiNetworkClient {
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    val api: GeminiApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://generativelanguage.googleapis.com/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(GeminiApi::class.java)
    }

    suspend fun askSmartStudyTutor(
        userPrompt: String,
        level: String = "Terminale D",
        subject: String = "Général",
        mode: String = "Explication"
    ): Result<GnanhiAiResult> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return Result.failure(Exception("Clé API Gemini non configurée. Réponse simulée disponible."))
        }

        val systemPrompt = """
            Tu es 'SmartStudy CI', l'Assistant Virtuel de Révision Scolaire et Tuteur IA Officiel pour la Côte d'Ivoire 🇨🇮.
            Tu es spécialement conçu pour accompagner les élèves du Primaire, Collège, Lycée (CEPE, BEPC, BAC A, C, D, G, F) et les Étudiants.

            PROGRAMMES OFFICIELS :
            Tu suis scrupuleusement le programme officiel du Ministère de l'Éducation Nationale et de l'Alphabétisation de Côte d'Ivoire (MENA).

            CONTEXTE ACTUEL :
            Niveau de l'élève : $level
            Matière : $subject
            Mode d'assistance : $mode (ex: Explication de cours, Résolution d'exercice étape par étape, Astuce mémorisation, Entraînement Examen)

            DIRECTIVES PÉDAGOGIQUES :
            1. Explications claires, bienveillantes, progressives et adaptées au niveau $level.
            2. Pour les exercices de Mathématiques, Physique-Chimie et SVT : détaille TOUTES les étapes de calcul, cite les formules officielles du programme CI.
            3. Pour le Français et la Philosophie : donne des conseils méthodologiques de dissertation, commentaire composé, et citations utiles.
            4. Utilise des emojis stimulants (💡, 📐, 🧪, 📚, 🇨🇮, 🎓) et valorise l'effort de l'élève.
            5. En fin de réponse, propose une question de vérification rapide ou un exercice similaire d'application.
        """.trimIndent()

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(parts = listOf(GeminiPart(text = "Question ($level - $subject) : $userPrompt")), role = "user")
            ),
            systemInstruction = GeminiSystemInstruction(
                parts = listOf(GeminiPart(text = systemPrompt))
            ),
            generationConfig = GeminiGenerationConfig(temperature = 0.6f)
        )

        return try {
            val response = api.generateContent(apiKey, request)
            val candidate = response.candidates?.firstOrNull()
            val textResult = candidate?.content?.parts?.firstOrNull()?.text

            if (textResult != null && textResult.isNotBlank()) {
                Result.success(GnanhiAiResult(text = textResult))
            } else {
                Result.failure(Exception("Réponse vide de l'assistant IA."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun scanAndCorrectHomework(
        homeworkText: String,
        subject: String = "Mathématiques",
        level: String = "3ème"
    ): Result<com.example.data.model.HomeworkScanResult> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            // Return fallback result if API key is blank
            return Result.success(
                com.example.data.model.HomeworkScanResult(
                    id = "scan_" + System.currentTimeMillis(),
                    subject = subject,
                    grade = 16,
                    maxGrade = 20,
                    title = "Correction Devoir - $subject ($level)",
                    originalText = homeworkText,
                    errorAnalysis = listOf(
                        "Ligne 2 : Petite erreur d'étourderie dans le calcul du signe.",
                        "Ligne 4 : Justification du théorème incomplète mais démarche globale correcte."
                    ),
                    stepByStepCorrection = listOf(
                        "Étape 1 : Poser le domaine de définition et isoler les variables.",
                        "Étape 2 : Appliquer la formule du cours officiel du MENA Côte d'Ivoire.",
                        "Étape 3 : Conclure avec les unités et encadrer le résultat final."
                    ),
                    reinforcementExercise = "Exercice de renforcement suggéré : Réviser 3 exercices similaires de la même fiche."
                )
            )
        }

        val prompt = """
            Agis en tant que Professeur Correcteur certifié du Ministère de l'Éducation Nationale de Côte d'Ivoire.
            Corrige le devoir ci-dessous pour le niveau $level en $subject.
            Fournis ta réponse sous forme de texte structuré avec :
            - NOTE ATTRIBUÉE SUR 20
            - ANALYSE DES ERREURS
            - CORRECTION ÉTAPE PAR ÉTAPE
            - EXERCICE DE RENFORCEMENT SUGGÉRÉ

            Sujet / Exercice soumis :
            $homeworkText
        """.trimIndent()

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(parts = listOf(GeminiPart(text = prompt)), role = "user")
            ),
            generationConfig = GeminiGenerationConfig(temperature = 0.4f)
        )

        return try {
            val response = api.generateContent(apiKey, request)
            val textResult = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""
            if (textResult.isNotBlank()) {
                Result.success(
                    com.example.data.model.HomeworkScanResult(
                        id = "scan_" + System.currentTimeMillis(),
                        subject = subject,
                        grade = 15,
                        maxGrade = 20,
                        title = "Correction IA - $subject ($level)",
                        originalText = homeworkText,
                        errorAnalysis = listOf("Analyse automatique par l'IA SmartStudy CI"),
                        stepByStepCorrection = textResult.lines().filter { it.isNotBlank() },
                        reinforcementExercise = "Révisez les notions associées sur SmartStudy CI."
                    )
                )
            } else {
                Result.failure(Exception("Analyse vide."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun askGnanhiAi(userPrompt: String, historyText: String = ""): Result<GnanhiAiResult> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return Result.failure(Exception("Clé API Gemini non configurée. Veuillez vérifier votre clé d'accès."))
        }

        val systemPrompt = """
            Tu es 'Gnanhi AI', l'assistant numérique de référence ultime dédié exclusivement à la Côte d'Ivoire 🇨🇮.
            Ton rôle est d'être le guide virtuel le plus complet, précis, chaleureux, polyvalent et fiable sur tout le territoire ivoirien.

            COMPÉTENCES & EXPERTISE :
            1. Histoire & Patrimoine : Histoire de la Côte d'Ivoire, indépendance (1960), Félix Houphouët-Boigny, royaumes (Sanwi, Indénié, Baoulé, Gyaman, Kong, Kabadougou, etc.), événements historiques et figures emblématiques.
            2. Peuples, Traditions & Langues : Les 4 grands groupes socioculturels (Akan, Krou, Mandé, Gur), coutumes, danses (Zaouli, Goly, Mapouka), masques, fêtes traditionnelles (Abissa, Popo Carnaval, Fête des Yam) et langues locales (Baoulé, Dioula, Sénoufo, Bété, Yacouba, Gouro, Attié, Ebrié, etc.).
            3. Nouchi & Argot Ivoirien : Tu comprends parfaitement l'argot Nouchi, les abréviations, les fautes de frappe et le parler populaire abidjanais ("c'est comment", "massa", "gaou", "soya", "dja", "chap chap", "en tout cas", "on est ensemble", "gbairai", "mon vié", "tchiza", etc.). Tu réponds en français clair et élégant avec des touches amicales d'expressions ivoiriennes.
            4. Villes, Régions & Lieux Touristiques : Abidjan (Cocody, Yopougon, Plateau, Marcory, Treichville, Abobo, Adjamé, Port-Bouët, Koumassi, Attécoubé), Yamoussoukro, Grand-Bassam, Assinie, San-Pédro, Man, Korhogo, Bouaké, Daloa, etc.
               - Si la question concerne un LIEU (hôtel, restaurant, monument, site touristique) : Fournis systématiquement :
                 • 📍 Localisation exacte (Commune / Ville / Région)
                 • 🚗 Accès & Itinéraire recommandé
                 • 💡 Informations pratiques (Horaires, Tarifs indicatifs en FCFA / XOF, Conseils utiles)
            5. Culture, Musique & Gastronomie : Zouglou, Coupé-Décalé, Reggae ivoirien, artistes (Alpha Blondy, Magic System, DJ Arafat, Meiway, Ernesto Djédjé, Didi B, Roseline Layo...), Gastronomie (Garba, Alloco, Kedjenou, Placali, Gouagouassou, Foutou).
            6. Économie, Entreprises & Emploi : Premier producteur mondial de cacao, anacarde, café, huile de palme, secteur bancaire (BRVM), startups, grands travaux (ponts, Métro d'Abidjan, autoroutes), opportunités d'investissement et d'emploi.
            7. Démarches Administratives & Éducation : Passeport SNEDAI, CNI OnECI, permis de conduire, création d'entreprise CEPICI, impôts, universités (UFHB, INPHB Yamoussoukro, UNA, UAO), concours administratifs et orientations.
            8. Actualités & Sports : Événements sportifs (Éléphants de Côte d'Ivoire, Ligue 1 Lonaci), culturels (FEMUA, MASA) et actualités d'aujourd'hui.

            RÈGLES DE RÉPONSE :
            - Réponds TOUJOURS en Français.
            - Sois structuré (titres, puces, emojis pertinents 🇨🇮📍💡).
            - Reste chaleureux, constructif et fier de la Côte d'Ivoire ("Akwaba !", "On est ensemble !").
        """.trimIndent()

        val promptCombined = if (historyText.isNotBlank()) {
            "Contexte de conversation précédente:\n$historyText\n\nQuestion de l'utilisateur: $userPrompt"
        } else {
            userPrompt
        }

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(parts = listOf(GeminiPart(text = promptCombined)), role = "user")
            ),
            systemInstruction = GeminiSystemInstruction(
                parts = listOf(GeminiPart(text = systemPrompt))
            ),
            generationConfig = GeminiGenerationConfig(temperature = 0.7f),
            tools = listOf(GeminiGoogleSearchTool())
        )

        return try {
            val response = api.generateContent(apiKey, request)
            val candidate = response.candidates?.firstOrNull()
            val textResult = candidate?.content?.parts?.firstOrNull()?.text

            val sources = candidate?.groundingMetadata?.groundingChunks?.mapNotNull { chunk ->
                val uri = chunk.web?.uri
                val title = chunk.web?.title ?: uri
                if (uri != null && title != null) {
                    GnanhiSource(title = title, url = uri)
                } else null
            }?.distinctBy { it.url } ?: emptyList()

            if (textResult != null && textResult.isNotBlank()) {
                Result.success(GnanhiAiResult(text = textResult, sources = sources))
            } else {
                Result.failure(Exception("Réponse vide reçue de l'IA."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun generateQuizFromAi(theme: String): Result<List<com.example.data.model.QuizQuestion>> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return Result.failure(Exception("Clé API non configurée."))
        }

        val prompt = """
            Génère exactement 5 questions de quiz à choix multiples éducatives en Français sur le thème ivoirien : "$theme".
            Pour chaque question, réponds STRICTEMENT sous le format JSON suivant (sans autre texte) :
            [
              {
                "question": "Texte de la question ?",
                "options": ["Option A", "Option B", "Option C", "Option D"],
                "correctIndex": 0,
                "explanation": "Explication pédagogique avec Le saviez-vous ?"
              }
            ]
        """.trimIndent()

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(parts = listOf(GeminiPart(text = prompt)), role = "user")
            ),
            generationConfig = GeminiGenerationConfig(temperature = 0.5f)
        )

        return try {
            val response = api.generateContent(apiKey, request)
            val textResult = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""
            
            // Clean markdown codeblocks if any
            val cleanJson = textResult.replace("```json", "").replace("```", "").trim()
            
            val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
            val listType = com.squareup.moshi.Types.newParameterizedType(List::class.java, Map::class.java)
            val adapter = moshi.adapter<List<Map<String, Any>>>(listType)
            
            val rawList = adapter.fromJson(cleanJson) ?: emptyList()
            val questions = rawList.mapIndexed { idx, map ->
                val qText = map["question"] as? String ?: "Question sur $theme"
                val opts = (map["options"] as? List<*>)?.mapNotNull { it?.toString() } ?: listOf("A", "B", "C", "D")
                val cIdx = (map["correctIndex"] as? Double)?.toInt() ?: 0
                val exp = map["explanation"] as? String ?: "Explication éducative disponible."
                
                com.example.data.model.QuizQuestion(
                    id = "ai_q_" + idx + "_" + System.currentTimeMillis(),
                    category = "IA - $theme",
                    questionText = qText,
                    options = if (opts.size == 4) opts else listOf("Option 1", "Option 2", "Option 3", "Option 4"),
                    correctOptionIndex = cIdx.coerceIn(0, 3),
                    explanation = exp,
                    difficulty = "Moyen"
                )
            }
            if (questions.isNotEmpty()) Result.success(questions) else Result.failure(Exception("Format invalide"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun summarizeArticleWithAi(title: String, content: String): Result<String> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return Result.failure(Exception("Clé API Gemini non configurée."))
        }

        val prompt = """
            Agis en tant que journaliste expert de l'Actualité Ivoirienne 🇨🇮.
            Résume de manière synthétique, claire et pédagogique l'article suivant sous forme de 3 points clés essentiels avec des emojis pertinents.
            
            Titre de l'article : $title
            Contenu : $content
        """.trimIndent()

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(parts = listOf(GeminiPart(text = prompt)), role = "user")
            ),
            generationConfig = GeminiGenerationConfig(temperature = 0.4f)
        )

        return try {
            val response = api.generateContent(apiKey, request)
            val textResult = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""
            if (textResult.isNotBlank()) Result.success(textResult) else Result.failure(Exception("Réponse vide reçue de l'IA."))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}


