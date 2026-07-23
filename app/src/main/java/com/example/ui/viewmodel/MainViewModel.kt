package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.CityWeather
import com.example.data.model.CulturalEvent
import com.example.data.model.CurrencyRate
import com.example.data.model.DishRecipe
import com.example.data.model.NewsArticle
import com.example.data.model.RadioStation
import com.example.data.remote.GeminiNetworkClient
import com.example.data.repository.AppRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

data class ChatMessage(
    val id: String = java.util.UUID.randomUUID().toString(),
    val sender: String, // "user" or "gnanhi"
    val text: String,
    val timestamp: String = SimpleDateFormat("HH:mm", Locale.FRENCH).format(Date())
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = AppRepository(database.articleDao(), database.radioDao())

    // --- Live Time (Abidjan GMT) ---
    private val _currentTimeGmt = MutableStateFlow("")
    val currentTimeGmt: StateFlow<String> = _currentTimeGmt.asStateFlow()

    private val _currentDateGmt = MutableStateFlow("")
    val currentDateGmt: StateFlow<String> = _currentDateGmt.asStateFlow()

    // --- Navigation Tabs ---
    // 0: Actualités, 1: Horloge & Météo, 2: Radios Direct, 3: Assistant IA Gnanhi, 4: Culture & Gastronomie, 5: Favoris
    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    fun selectTab(index: Int) {
        _selectedTab.value = index
    }

    // --- News Articles State ---
    private val _articles = MutableStateFlow<List<NewsArticle>>(emptyList())
    val articles: StateFlow<List<NewsArticle>> = _articles.asStateFlow()

    private val _selectedCategory = MutableStateFlow("Tous")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedArticle = MutableStateFlow<NewsArticle?>(null)
    val selectedArticle: StateFlow<NewsArticle?> = _selectedArticle.asStateFlow()

    val savedArticles = repository.savedArticles.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val favoriteRadios = repository.favoriteRadios.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun toggleFavoriteRadio(radio: RadioStation) {
        viewModelScope.launch {
            val isFav = favoriteRadios.value.any { it.id == radio.id }
            if (isFav) {
                repository.removeFavoriteRadio(radio.id)
            } else {
                repository.toggleFavoriteRadio(radio)
            }
        }
    }

    fun removeFavoriteRadio(id: String) {
        viewModelScope.launch {
            repository.removeFavoriteRadio(id)
        }
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun openArticle(article: NewsArticle) {
        _selectedArticle.value = article
    }

    fun closeArticle() {
        _selectedArticle.value = null
    }

    fun toggleSaveArticle(article: NewsArticle) {
        viewModelScope.launch {
            val isCurrentlySaved = savedArticles.value.any { it.id == article.id }
            if (isCurrentlySaved) {
                repository.removeArticle(article.id)
            } else {
                repository.toggleSaveArticle(article)
            }
        }
    }

    fun removeArticle(id: String) {
        viewModelScope.launch {
            repository.removeArticle(id)
        }
    }

    // --- Weather & Currency ---
    val weatherList: List<CityWeather> = repository.getIvoirienneWeather()
    val currencyRates: List<CurrencyRate> = repository.getCurrencyRates()

    private val _converterAmount = MutableStateFlow("100")
    val converterAmount: StateFlow<String> = _converterAmount.asStateFlow()

    private val _selectedCurrencyCode = MutableStateFlow("EUR")
    val selectedCurrencyCode: StateFlow<String> = _selectedCurrencyCode.asStateFlow()

    fun setConverterAmount(amount: String) {
        _converterAmount.value = amount.filter { it.isDigit() || it == '.' }
    }

    fun setSelectedCurrencyCode(code: String) {
        _selectedCurrencyCode.value = code
    }

    fun getCalculatedXof(): Double {
        val valDouble = _converterAmount.value.toDoubleOrNull() ?: 0.0
        val rateObj = currencyRates.firstOrNull { it.code == _selectedCurrencyCode.value }
        return valDouble * (rateObj?.xofValue ?: 655.957)
    }

    // --- Live Radio Player ---
    val radioList: List<RadioStation> = repository.getRadioStations()

    private val _currentRadio = MutableStateFlow<RadioStation?>(radioList.firstOrNull())
    val currentRadio: StateFlow<RadioStation?> = _currentRadio.asStateFlow()

    private val _isPlayingRadio = MutableStateFlow(false)
    val isPlayingRadio: StateFlow<Boolean> = _isPlayingRadio.asStateFlow()

    private val _radioVolume = MutableStateFlow(0.8f)
    val radioVolume: StateFlow<Float> = _radioVolume.asStateFlow()

    fun selectRadio(station: RadioStation) {
        _currentRadio.value = station
        _isPlayingRadio.value = true
    }

    fun togglePlayRadio() {
        _isPlayingRadio.value = !_isPlayingRadio.value
    }

    fun setRadioVolume(volume: Float) {
        _radioVolume.value = volume
    }

    // --- AI Assistant "Gnanhi AI" ---
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                sender = "gnanhi",
                text = "Akwaba ! Je suis Gnanhi, ton assistant IA ivoirien. Pose-moi tes questions sur l'actualité à Abidjan, le prix du cacao, les meilleures adresses de Garba ou les événements culturels en Côte d'Ivoire !"
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isGeneratingAi = MutableStateFlow(false)
    val isGeneratingAi: StateFlow<Boolean> = _isGeneratingAi.asStateFlow()

    private val _aiInputText = MutableStateFlow("")
    val aiInputText: StateFlow<String> = _aiInputText.asStateFlow()

    fun setAiInputText(text: String) {
        _aiInputText.value = text
    }

    fun sendAiPrompt(prompt: String = _aiInputText.value) {
        if (prompt.isBlank() || _isGeneratingAi.value) return

        val userMsg = ChatMessage(sender = "user", text = prompt)
        _chatMessages.value = _chatMessages.value + userMsg
        _aiInputText.value = ""
        _isGeneratingAi.value = true

        viewModelScope.launch {
            val historyContext = _chatMessages.value.takeLast(4).joinToString("\n") { "${it.sender}: ${it.text}" }
            val result = GeminiNetworkClient.askGnanhiAi(prompt, historyContext)
            
            _isGeneratingAi.value = false
            result.onSuccess { responseText ->
                val gnanhiMsg = ChatMessage(sender = "gnanhi", text = responseText)
                _chatMessages.value = _chatMessages.value + gnanhiMsg
            }.onFailure { error ->
                val errorMsg = ChatMessage(
                    sender = "gnanhi",
                    text = "Désolé ! Une petite hésitation du réseau : ${error.localizedMessage ?: "Vérifiez votre clé API Gemini ou votre connexion Internet."}"
                )
                _chatMessages.value = _chatMessages.value + errorMsg
            }
        }
    }

    fun clearChat() {
        _chatMessages.value = listOf(
            ChatMessage(
                sender = "gnanhi",
                text = "Discussion réinitialisée. Que veux-tu savoir aujourd'hui sur l'Heure Ivoirienne ?"
            )
        )
    }

    // --- Culture & Recipes ---
    val culturalEvents: List<CulturalEvent> = repository.getCulturalEvents()
    val recipes: List<DishRecipe> = repository.getIvoirienneRecipes()

    init {
        _articles.value = repository.getNewsArticles()
        startGmtClock()
    }

    private fun startGmtClock() {
        viewModelScope.launch {
            val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.FRENCH).apply {
                timeZone = TimeZone.getTimeZone("GMT")
            }
            val dateFormat = SimpleDateFormat("EEEE d MMMM yyyy", Locale.FRENCH).apply {
                timeZone = TimeZone.getTimeZone("GMT")
            }

            while (true) {
                val now = Date()
                _currentTimeGmt.value = timeFormat.format(now) + " GMT"
                _currentDateGmt.value = dateFormat.format(now).replaceFirstChar { it.uppercase() }
                delay(1000)
            }
        }
    }
}
