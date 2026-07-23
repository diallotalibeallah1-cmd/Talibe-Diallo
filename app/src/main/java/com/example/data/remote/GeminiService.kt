package com.example.data.remote

import com.example.BuildConfig
import com.squareup.moshi.Json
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

data class GeminiRequest(
    val contents: List<GeminiContent>,
    val systemInstruction: GeminiSystemInstruction? = null,
    val generationConfig: GeminiGenerationConfig? = null
)

data class GeminiCandidate(
    val content: GeminiContent?
)

data class GeminiResponse(
    val candidates: List<GeminiCandidate>?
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

    suspend fun askGnanhiAi(userPrompt: String, historyText: String = ""): Result<String> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return Result.failure(Exception("Clé API Gemini non configurée. Veuillez ajouter votre GEMINI_API_KEY."))
        }

        val systemPrompt = """
            Tu es 'Gnanhi AI' (ou Akwaba AI), un assistant virtuel chaleureux, cultivé et très bien informé sur la Côte d'Ivoire.
            Tu parles parfaitement français avec des touches amicales d'expressions ivoiriennes et de Nouchi quand approprié ('Akwaba', 'C'est doux', 'Y'a pas deux', 'On est ensemble', 'C'est propre').
            Tu réponds aux questions sur l'actualité ivoirienne, la météo à Abidjan, la culture, la musique Zouglou/Coupe-Décalé, la gastronomie (Garba, Alloco, Kedjenou, Placali) et le tourisme en Côte d'Ivoire.
            Reste constructif, clair, concis et formatique.
        """.trimIndent()

        val promptCombined = if (historyText.isNotBlank()) {
            "Contexte précédent: $historyText\nQuestion de l'utilisateur: $userPrompt"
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
            generationConfig = GeminiGenerationConfig(temperature = 0.7f)
        )

        return try {
            val response = api.generateContent(apiKey, request)
            val textResult = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            if (textResult != null && textResult.isNotBlank()) {
                Result.success(textResult)
            } else {
                Result.failure(Exception("Réponse vide reçue de l'IA."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

private fun String?.isNull_or_Empty(): Boolean = this == null || this.trim().isEmpty()
