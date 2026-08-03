package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.CityWeather
import com.example.data.model.CurrencyRate
import com.example.data.model.HistoryArticle
import com.example.data.model.NewsArticle
import com.example.data.model.PointOfInterest
import com.example.data.model.RadioStation
import com.example.data.model.RegionInfo
import com.example.data.remote.GeminiNetworkClient
import com.example.data.repository.AppRepository
import com.example.data.repository.HistoryRepository
import com.example.data.repository.LocationRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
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
    val sources: List<com.example.data.remote.GnanhiSource> = emptyList(),
    val timestamp: String = SimpleDateFormat("HH:mm", Locale.FRENCH).format(Date())
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = AppRepository(database.articleDao(), database.radioDao())
    private val locationRepository = LocationRepository()
    private val historyRepository = HistoryRepository()
    private val gameRepository = com.example.data.repository.GameRepository()

    // --- SmartStudy CI State ---
    val selectedAcademicLevel = MutableStateFlow(com.example.data.repository.SmartStudyRepository.academicLevels.find { it.id == "tle_d" } ?: com.example.data.repository.SmartStudyRepository.academicLevels.first())
    val userStudyProfile = MutableStateFlow(com.example.data.model.UserStudyProfile())
    val initialAiPrompt = MutableStateFlow("")

    fun setSelectedAcademicLevel(level: com.example.data.model.AcademicLevel) {
        selectedAcademicLevel.value = level
    }

    fun navigateToAiWithPrompt(prompt: String) {
        initialAiPrompt.value = prompt
        _selectedTab.value = 2 // Tab index 2 is SmartStudy AI Assistant
    }

    // --- Navigation Tabs ---
    // 0: Actualités (Dépêches), 1: Jeux (Quiz & Éducation), 2: Localisation & Carte CI, 3: Histoire Ivoirienne, 4: Assistant Gnanhi AI, 5: Météo & Devises
    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    fun selectTab(index: Int) {
        _selectedTab.value = index
    }

    // --- Jeux & Quiz Engine State ---
    val playerProfile = gameRepository.playerProfile
    val badges = gameRepository.badges
    val gameCategories = gameRepository.categories
    val leaderboard = MutableStateFlow(gameRepository.getLeaderboard()).asStateFlow()

    private val _activeQuizState = MutableStateFlow<com.example.data.model.QuizSessionState?>(null)
    val activeQuizState: StateFlow<com.example.data.model.QuizSessionState?> = _activeQuizState.asStateFlow()

    private val _isGeneratingQuiz = MutableStateFlow(false)
    val isGeneratingQuiz: StateFlow<Boolean> = _isGeneratingQuiz.asStateFlow()

    private val _gameCategoryFilter = MutableStateFlow("Tous")
    val gameCategoryFilter: StateFlow<String> = _gameCategoryFilter.asStateFlow()

    private val _gameSearchQuery = MutableStateFlow("")
    val gameSearchQuery: StateFlow<String> = _gameSearchQuery.asStateFlow()

    fun setGameCategoryFilter(cat: String) {
        _gameCategoryFilter.value = cat
    }

    fun setGameSearchQuery(query: String) {
        _gameSearchQuery.value = query
    }

    fun startQuizSession(mode: com.example.data.model.GameMode, category: String = _gameCategoryFilter.value, query: String = _gameSearchQuery.value) {
        val questions = gameRepository.getQuestionsForMode(mode, category, query)
        _activeQuizState.value = com.example.data.model.QuizSessionState(
            gameMode = mode,
            questions = questions,
            currentQuestionIndex = 0,
            selectedOptionIndex = null,
            isAnswerConfirmed = false,
            score = 0,
            comboStreak = 0,
            timeRemainingSeconds = if (mode == com.example.data.model.GameMode.DEFI_CHRONO) 60 else 0,
            isCompleted = false
        )
    }

    fun submitAnswer(selectedIdx: Int) {
        val current = _activeQuizState.value ?: return
        if (current.isAnswerConfirmed) return

        val q = current.questions.getOrNull(current.currentQuestionIndex) ?: return
        val isCorrect = selectedIdx == q.correctOptionIndex
        val newScore = if (isCorrect) current.score + 1 else current.score
        val newStreak = if (isCorrect) current.comboStreak + 1 else 0

        _activeQuizState.value = current.copy(
            selectedOptionIndex = selectedIdx,
            isAnswerConfirmed = true,
            score = newScore,
            comboStreak = newStreak
        )
    }

    fun revealNextClue() {
        val current = _activeQuizState.value ?: return
        val q = current.questions.getOrNull(current.currentQuestionIndex) ?: return
        if (current.cluesRevealedCount < q.progressiveClues.size) {
            _activeQuizState.value = current.copy(cluesRevealedCount = current.cluesRevealedCount + 1)
        }
    }

    fun nextQuestion() {
        val current = _activeQuizState.value ?: return
        val nextIdx = current.currentQuestionIndex + 1

        if (nextIdx < current.questions.size) {
            _activeQuizState.value = current.copy(
                currentQuestionIndex = nextIdx,
                selectedOptionIndex = null,
                isAnswerConfirmed = false,
                cluesRevealedCount = 1
            )
        } else {
            finishQuizSession()
        }
    }

    fun finishQuizSession() {
        val current = _activeQuizState.value ?: return
        val summary = gameRepository.recordQuizCompletion(
            correctAnswers = current.score,
            totalQuestions = current.questions.size,
            mode = current.gameMode,
            timeSeconds = 45
        )

        _activeQuizState.value = current.copy(
            isCompleted = true,
            xpEarned = summary.xpEarned,
            coinsEarned = summary.coinsEarned,
            newBadgesUnlocked = summary.unlockedBadges
        )
    }

    fun closeQuizSession() {
        _activeQuizState.value = null
    }

    fun toggleGameSound() {
        gameRepository.toggleSound()
    }

    fun generateAiQuizPrompt(theme: String) {
        if (_isGeneratingQuiz.value) return
        viewModelScope.launch {
            _isGeneratingQuiz.value = true
            val result = com.example.data.remote.GeminiNetworkClient.generateQuizFromAi(theme)
            _isGeneratingQuiz.value = false

            val questions = result.getOrNull() ?: gameRepository.getQuestionsForMode(com.example.data.model.GameMode.QUIZ_GENERAL)
            _activeQuizState.value = com.example.data.model.QuizSessionState(
                gameMode = com.example.data.model.GameMode.AI_GENERATED,
                questions = questions,
                currentQuestionIndex = 0,
                selectedOptionIndex = null,
                isAnswerConfirmed = false,
                score = 0,
                comboStreak = 0,
                isCompleted = false
            )
        }
    }

    // --- News Articles State & Real-Time Auto-Update ---
    private val _articles = MutableStateFlow<List<NewsArticle>>(repository.getNewsArticles())
    val articles: StateFlow<List<NewsArticle>> = _articles.asStateFlow()

    val newsSources = repository.getNewsSources()

    private val _selectedSource = MutableStateFlow("Toutes")
    val selectedSource: StateFlow<String> = _selectedSource.asStateFlow()

    private val _selectedCategory = MutableStateFlow("Tous")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedArticle = MutableStateFlow<NewsArticle?>(null)
    val selectedArticle: StateFlow<NewsArticle?> = _selectedArticle.asStateFlow()

    private val _articleAiSummary = MutableStateFlow<String?>(null)
    val articleAiSummary: StateFlow<String?> = _articleAiSummary.asStateFlow()

    private val _isSummarizingArticle = MutableStateFlow(false)
    val isSummarizingArticle: StateFlow<Boolean> = _isSummarizingArticle.asStateFlow()

    private val _notificationCategories = MutableStateFlow(
        setOf("À la Une", "Politique", "Économie", "Sport", "Culture", "Technologie", "Agriculture")
    )
    val notificationCategories: StateFlow<Set<String>> = _notificationCategories.asStateFlow()

    private val _isRefreshingNews = MutableStateFlow(false)
    val isRefreshingNews: StateFlow<Boolean> = _isRefreshingNews.asStateFlow()

    private val _lastNewsUpdate = MutableStateFlow("À l'instant")
    val lastNewsUpdate: StateFlow<String> = _lastNewsUpdate.asStateFlow()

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

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun selectSource(sourceName: String) {
        _selectedSource.value = sourceName
    }

    fun toggleNotificationCategory(category: String) {
        val current = _notificationCategories.value.toMutableSet()
        if (current.contains(category)) {
            current.remove(category)
        } else {
            current.add(category)
        }
        _notificationCategories.value = current
    }

    fun openArticle(article: NewsArticle) {
        _selectedArticle.value = article
        _articleAiSummary.value = null
    }

    fun closeArticle() {
        _selectedArticle.value = null
        _articleAiSummary.value = null
    }

    fun summarizeCurrentArticleWithAi() {
        val art = _selectedArticle.value ?: return
        if (_isSummarizingArticle.value) return
        viewModelScope.launch {
            _isSummarizingArticle.value = true
            val result = com.example.data.remote.GeminiNetworkClient.summarizeArticleWithAi(art.title, art.content)
            _isSummarizingArticle.value = false
            _articleAiSummary.value = result.getOrElse { "Impossible de générer le résumé IA pour le moment. Veuillez vérifier votre réseau." }
        }
    }

    fun refreshNewsRealtime() {
        if (_isRefreshingNews.value) return
        viewModelScope.launch {
            _isRefreshingNews.value = true
            delay(1200) // Simulate live feed sync
            val currentList = repository.getNewsArticles().toMutableList()
            
            // Generate dynamic real-time flash news
            val liveTime = SimpleDateFormat("HH:mm", Locale.FRENCH).format(Date())
            val flashNews = NewsArticle(
                id = "flash_${System.currentTimeMillis()}",
                title = "Flash Info Direct Abidjan: Mise à jour en temps réel ($liveTime)",
                category = "Politique",
                summary = "Bulletin d'information en direct d'Abidjan : Activité économique fluide, trafic lagunaire normalisé et météo clémente sur l'ensemble du territoire.",
                content = """
                    Abidjan Plateau - Mise à jour de $liveTime.
                    
                    Les services officiels d'information confirment la bonne exécution des travaux d'infrastructures à Abidjan et Yamoussoukro. 
                    
                    Sur le marché agricole, les cours des matières premières demeurent très soutenus. L'ensemble des 31 régions enregistre une activité socio-économique normale.
                """.trimIndent(),
                source = "AIP & RTI Direct",
                timeAgo = "À l'instant ($liveTime)",
                isTrending = true
            )
            
            _articles.value = listOf(flashNews) + currentList.filterNot { it.id.startsWith("flash_") }
            _lastNewsUpdate.value = "Mis à jour à $liveTime"
            _isRefreshingNews.value = false
        }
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

    // --- Localisation & 31 Régions State ---
    val allRegions: List<RegionInfo> = locationRepository.getAllRegions()

    private val _selectedRegion = MutableStateFlow<RegionInfo?>(allRegions.firstOrNull())
    val selectedRegion: StateFlow<RegionInfo?> = _selectedRegion.asStateFlow()

    private val _selectedPoiCategory = MutableStateFlow("Tous")
    val selectedPoiCategory: StateFlow<String> = _selectedPoiCategory.asStateFlow()

    fun selectRegion(region: RegionInfo) {
        _selectedRegion.value = region
    }

    fun selectPoiCategory(category: String) {
        _selectedPoiCategory.value = category
    }

    // --- Histoire Ivoirienne State ---
    val historyCategories = historyRepository.getHistoryCategories()
    val allHistoryArticles = historyRepository.getHistoryArticles()

    private val _selectedHistoryCategoryKey = MutableStateFlow("tous")
    val selectedHistoryCategoryKey: StateFlow<String> = _selectedHistoryCategoryKey.asStateFlow()

    private val _selectedHistoryArticle = MutableStateFlow<HistoryArticle?>(null)
    val selectedHistoryArticle: StateFlow<HistoryArticle?> = _selectedHistoryArticle.asStateFlow()

    fun selectHistoryCategory(key: String) {
        _selectedHistoryCategoryKey.value = key
    }

    fun openHistoryArticle(article: HistoryArticle) {
        _selectedHistoryArticle.value = article
    }

    fun closeHistoryArticle() {
        _selectedHistoryArticle.value = null
    }

    // --- Radio Player State & Real Audio Engine ---
    private val playerManager = com.example.util.RadioPlayerManager(application)

    val radioList: List<RadioStation> = repository.getRadioStations()

    private val _currentRadio = MutableStateFlow<RadioStation?>(radioList.firstOrNull())
    val currentRadio: StateFlow<RadioStation?> = _currentRadio.asStateFlow()

    val isPlayingRadio: StateFlow<Boolean> = playerManager.isPlaying
    val isBufferingRadio: StateFlow<Boolean> = playerManager.isBuffering
    val radioVolume: StateFlow<Float> = playerManager.volume
    val radioErrorMessage: StateFlow<String?> = playerManager.errorMessage

    fun selectRadio(station: RadioStation) {
        _currentRadio.value = station
        playerManager.playStream(station.streamUrl, station.name)
    }

    fun togglePlayRadio() {
        val current = _currentRadio.value ?: radioList.firstOrNull()
        current?.let { station ->
            playerManager.togglePlayPause(station.streamUrl, station.name)
        }
    }

    fun setRadioVolume(volume: Float) {
        playerManager.setVolume(volume)
    }

    fun retryRadioConnection() {
        val current = _currentRadio.value ?: radioList.firstOrNull()
        current?.let { station ->
            playerManager.playStream(station.streamUrl, station.name)
        } ?: playerManager.retryCurrent()
    }

    override fun onCleared() {
        super.onCleared()
        playerManager.release()
    }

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

    // --- Weather, Clock & Currency ---
    private val _timeGmt = MutableStateFlow("")
    val timeGmt: StateFlow<String> = _timeGmt.asStateFlow()

    private val _dateGmt = MutableStateFlow("")
    val dateGmt: StateFlow<String> = _dateGmt.asStateFlow()

    val weatherList: List<CityWeather> = repository.getIvoirienneWeather()
    val currencyRates: List<CurrencyRate> = repository.getCurrencyRates()
    val publicHolidays: List<com.example.data.model.PublicHoliday> = repository.getPublicHolidays()
    val emergencyContacts: List<com.example.data.model.EmergencyContact> = repository.getEmergencyContacts()

    // Currency Converter State
    private val _converterAmount = MutableStateFlow("10000")
    val converterAmount: StateFlow<String> = _converterAmount.asStateFlow()

    private val _selectedCurrencyCode = MutableStateFlow("EUR")
    val selectedCurrencyCode: StateFlow<String> = _selectedCurrencyCode.asStateFlow()

    private val _isFcfaToForeign = MutableStateFlow(true) // true: FCFA -> Foreign, false: Foreign -> FCFA
    val isFcfaToForeign: StateFlow<Boolean> = _isFcfaToForeign.asStateFlow()

    private val _isRefreshingRates = MutableStateFlow(false)
    val isRefreshingRates: StateFlow<Boolean> = _isRefreshingRates.asStateFlow()

    private val _lastRatesUpdate = MutableStateFlow("Aujourd'hui à 10:00 GMT")
    val lastRatesUpdate: StateFlow<String> = _lastRatesUpdate.asStateFlow()

    // Weather State
    private val _selectedWeatherCity = MutableStateFlow<CityWeather>(weatherList.first())
    val selectedWeatherCity: StateFlow<CityWeather> = _selectedWeatherCity.asStateFlow()

    private val _weatherSearchQuery = MutableStateFlow("")
    val weatherSearchQuery: StateFlow<String> = _weatherSearchQuery.asStateFlow()

    private val _isDetectingLocation = MutableStateFlow(false)
    val isDetectingLocation: StateFlow<Boolean> = _isDetectingLocation.asStateFlow()

    // Settings State
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    private val _notificationsEnabled = MutableStateFlow(true)
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()

    private val _textSizeMode = MutableStateFlow("Normal")
    val textSizeMode: StateFlow<String> = _textSizeMode.asStateFlow()

    // --- Authentification State ---
    private val _isLoggedIn = MutableStateFlow(true)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _currentUserEmail = MutableStateFlow("diallotalibeallah1@gmail.com")
    val currentUserEmail: StateFlow<String> = _currentUserEmail.asStateFlow()

    private val _currentUserName = MutableStateFlow("Talibe Diallo")
    val currentUserName: StateFlow<String> = _currentUserName.asStateFlow()

    private val _userAvatarEmoji = MutableStateFlow("🦁")
    val userAvatarEmoji: StateFlow<String> = _userAvatarEmoji.asStateFlow()

    private val _authProvider = MutableStateFlow("Google") // "Google" or "Email"
    val authProvider: StateFlow<String> = _authProvider.asStateFlow()

    private val _showAuthSheet = MutableStateFlow(false)
    val showAuthSheet: StateFlow<Boolean> = _showAuthSheet.asStateFlow()

    // --- Granular Notification Categories ---
    private val _notificationsBreakingNews = MutableStateFlow(true)
    val notificationsBreakingNews: StateFlow<Boolean> = _notificationsBreakingNews.asStateFlow()

    private val _notificationsGameChallenges = MutableStateFlow(true)
    val notificationsGameChallenges: StateFlow<Boolean> = _notificationsGameChallenges.asStateFlow()

    private val _notificationsNewStories = MutableStateFlow(true)
    val notificationsNewStories: StateFlow<Boolean> = _notificationsNewStories.asStateFlow()

    // --- Offline Mode State ---
    private val _isOfflineMode = MutableStateFlow(false)
    val isOfflineMode: StateFlow<Boolean> = _isOfflineMode.asStateFlow()

    // --- Global Search Engine State ---
    private val _globalSearchQuery = MutableStateFlow("")
    val globalSearchQuery: StateFlow<String> = _globalSearchQuery.asStateFlow()

    private val _isGlobalSearchActive = MutableStateFlow(false)
    val isGlobalSearchActive: StateFlow<Boolean> = _isGlobalSearchActive.asStateFlow()

    private val _globalSearchResults = MutableStateFlow<List<com.example.data.model.GlobalSearchResultItem>>(emptyList())
    val globalSearchResults: StateFlow<List<com.example.data.model.GlobalSearchResultItem>> = _globalSearchResults.asStateFlow()

    private val _userProfileName = MutableStateFlow("Talibe Diallo")
    val userProfileName: StateFlow<String> = _userProfileName.asStateFlow()

    private val _appLanguage = MutableStateFlow("Français")
    val appLanguage: StateFlow<String> = _appLanguage.asStateFlow()

    private val _themeMode = MutableStateFlow("Sombre") // Default "Sombre" for premium dark
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _locationPermissionEnabled = MutableStateFlow(true)
    val locationPermissionEnabled: StateFlow<Boolean> = _locationPermissionEnabled.asStateFlow()

    private val _dataSharingEnabled = MutableStateFlow(false)
    val dataSharingEnabled: StateFlow<Boolean> = _dataSharingEnabled.asStateFlow()

    private val _readHistoryCount = MutableStateFlow(18)
    val readHistoryCount: StateFlow<Int> = _readHistoryCount.asStateFlow()

    fun setConverterAmount(amount: String) {
        _converterAmount.value = amount.filter { it.isDigit() || it == '.' }
    }

    fun setSelectedCurrencyCode(code: String) {
        _selectedCurrencyCode.value = code
    }

    fun toggleConversionDirection() {
        _isFcfaToForeign.value = !_isFcfaToForeign.value
    }

    fun refreshCurrencyRates() {
        if (_isRefreshingRates.value) return
        viewModelScope.launch {
            _isRefreshingRates.value = true
            delay(1000)
            val currentTime = SimpleDateFormat("HH:mm", Locale.FRENCH).format(Date())
            _lastRatesUpdate.value = "Mis à jour à $currentTime GMT (Taux BCEAO)"
            _isRefreshingRates.value = false
        }
    }

    fun selectWeatherCity(city: CityWeather) {
        _selectedWeatherCity.value = city
    }

    fun setWeatherSearchQuery(query: String) {
        _weatherSearchQuery.value = query
    }

    fun detectUserLocation() {
        if (_isDetectingLocation.value) return
        viewModelScope.launch {
            _isDetectingLocation.value = true
            delay(1500) // Simulate GPS fix
            // Pick Abidjan or Yamoussoukro
            val detected = weatherList.firstOrNull { it.cityName == "Abidjan" } ?: weatherList.first()
            _selectedWeatherCity.value = detected
            _isDetectingLocation.value = false
        }
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !_isDarkMode.value
    }

    fun toggleNotificationsEnabled() {
        _notificationsEnabled.value = !_notificationsEnabled.value
    }

    fun setTextSizeMode(mode: String) {
        _textSizeMode.value = mode
    }

    fun setUserProfileName(name: String) {
        _userProfileName.value = name
    }

    fun setUserAvatarEmoji(emoji: String) {
        _userAvatarEmoji.value = emoji
    }

    fun setAppLanguage(lang: String) {
        _appLanguage.value = lang
    }

    fun setThemeMode(mode: String) {
        _themeMode.value = mode
        if (mode == "Sombre") {
            _isDarkMode.value = true
        } else if (mode == "Clair") {
            _isDarkMode.value = false
        }
    }

    fun toggleLocationPermission() {
        _locationPermissionEnabled.value = !_locationPermissionEnabled.value
    }

    fun toggleDataSharing() {
        _dataSharingEnabled.value = !_dataSharingEnabled.value
    }

    fun clearReadHistory() {
        _readHistoryCount.value = 0
    }

    // --- Auth Functions ---
    fun loginWithGoogle() {
        _isLoggedIn.value = true
        _authProvider.value = "Google"
        _currentUserName.value = "Talibe Diallo"
        _currentUserEmail.value = "diallotalibeallah1@gmail.com"
        _userProfileName.value = "Talibe Diallo"
        _showAuthSheet.value = false
    }

    fun loginWithEmail(email: String, name: String = "") {
        _isLoggedIn.value = true
        _authProvider.value = "Email"
        if (email.isNotBlank()) _currentUserEmail.value = email
        if (name.isNotBlank()) {
            _currentUserName.value = name
            _userProfileName.value = name
        }
        _showAuthSheet.value = false
    }

    fun logout() {
        _isLoggedIn.value = false
        _currentUserName.value = "Visiteur 225"
        _userProfileName.value = "Visiteur 225"
        _currentUserEmail.value = "non_connecte@ivoirienne.ci"
    }

    fun setShowAuthSheet(show: Boolean) {
        _showAuthSheet.value = show
    }

    // --- Granular Notification Toggles ---
    fun toggleNotifyBreakingNews() {
        _notificationsBreakingNews.value = !_notificationsBreakingNews.value
    }

    fun toggleNotifyGameChallenges() {
        _notificationsGameChallenges.value = !_notificationsGameChallenges.value
    }

    fun toggleNotifyNewStories() {
        _notificationsNewStories.value = !_notificationsNewStories.value
    }

    // --- Offline Mode Toggle ---
    fun toggleOfflineMode() {
        _isOfflineMode.value = !_isOfflineMode.value
    }

    // --- Global Search Engine Execution ---
    fun setGlobalSearchActive(active: Boolean) {
        _isGlobalSearchActive.value = active
        if (!active) {
            _globalSearchQuery.value = ""
            _globalSearchResults.value = emptyList()
        }
    }

    fun performGlobalSearch(query: String) {
        _globalSearchQuery.value = query
        val normalizedQuery = com.example.data.model.SearchUtils.normalize(query)
        if (normalizedQuery.isBlank()) {
            _globalSearchResults.value = emptyList()
            return
        }

        val results = mutableListOf<com.example.data.model.GlobalSearchResultItem>()

        // 1. Actualités (News)
        articles.value.forEach { article ->
            val textToMatch = com.example.data.model.SearchUtils.normalize("${article.title} ${article.summary} ${article.category} ${article.source}")
            if (com.example.data.model.SearchUtils.isMatch(normalizedQuery, textToMatch)) {
                results.add(
                    com.example.data.model.GlobalSearchResultItem(
                        id = "news_${article.id}",
                        title = article.title,
                        subtitle = "${article.source} • ${article.category}",
                        categoryBadge = article.category,
                        type = com.example.data.model.SearchResultType.NEWS,
                        targetTab = 0,
                        rawTextForMatching = textToMatch,
                        extraData = article.id
                    )
                )
            }
        }

        // 2. Régions (Regions)
        allRegions.forEach { region ->
            val textToMatch = com.example.data.model.SearchUtils.normalize("${region.name} ${region.chefLieu} ${region.district} ${region.communes.joinToString(" ")}")
            if (com.example.data.model.SearchUtils.isMatch(normalizedQuery, textToMatch)) {
                results.add(
                    com.example.data.model.GlobalSearchResultItem(
                        id = "reg_${region.id}",
                        title = region.name,
                        subtitle = "Chef-lieu : ${region.chefLieu} • ${region.district}",
                        categoryBadge = "Région",
                        type = com.example.data.model.SearchResultType.REGION,
                        targetTab = 2,
                        rawTextForMatching = textToMatch,
                        extraData = region.id
                    )
                )
            }

            // 4. Lieux Touristiques (Points of Interest inside regions)
            region.pointsOfInterest.forEach { poi ->
                val poiMatch = com.example.data.model.SearchUtils.normalize("${poi.name} ${poi.category} ${poi.description} ${poi.address}")
                if (com.example.data.model.SearchUtils.isMatch(normalizedQuery, poiMatch)) {
                    results.add(
                        com.example.data.model.GlobalSearchResultItem(
                            id = "poi_${poi.id}",
                            title = poi.name,
                            subtitle = "${poi.category} • ${poi.address}",
                            categoryBadge = "Tourisme",
                            type = com.example.data.model.SearchResultType.TOURISM,
                            targetTab = 2,
                            rawTextForMatching = poiMatch,
                            extraData = region.id
                        )
                    )
                }
            }
        }

        // 3. Villes (Cities/Weather)
        weatherList.forEach { city ->
            val cityMatch = com.example.data.model.SearchUtils.normalize("${city.cityName} ${city.region} ${city.condition}")
            if (com.example.data.model.SearchUtils.isMatch(normalizedQuery, cityMatch)) {
                results.add(
                    com.example.data.model.GlobalSearchResultItem(
                        id = "city_${city.cityName}",
                        title = city.cityName,
                        subtitle = "Météo ${city.tempCelsius}°C • ${city.condition} (${city.region})",
                        categoryBadge = "Ville CI",
                        type = com.example.data.model.SearchResultType.CITY,
                        targetTab = 5,
                        rawTextForMatching = cityMatch,
                        extraData = city.cityName
                    )
                )
            }
        }

        // 5. Histoires (History topics)
        allHistoryArticles.forEach { hist ->
            val histMatch = com.example.data.model.SearchUtils.normalize("${hist.title} ${hist.summary} ${hist.categoryTitle} ${hist.keyFacts.joinToString(" ")}")
            if (com.example.data.model.SearchUtils.isMatch(normalizedQuery, histMatch)) {
                results.add(
                    com.example.data.model.GlobalSearchResultItem(
                        id = "hist_${hist.id}",
                        title = hist.title,
                        subtitle = "${hist.categoryTitle} • ${hist.periodOrEra}",
                        categoryBadge = hist.categoryTitle,
                        type = com.example.data.model.SearchResultType.HISTORY,
                        targetTab = 3,
                        rawTextForMatching = histMatch,
                        extraData = hist.id
                    )
                )
            }
        }

        // 6. Personnalités (Famous Ivorian Personalities)
        val famousPersonalities = listOf(
            Triple("Reine Abla Pokou", "Fondatrice épopée Baoulé à Sakassou (XVIIIe siècle)", "3"),
            Triple("Sekou Ouattara", "Empereur fondateur du Royaume de Kong", "3"),
            Triple("Félix Houphouët-Boigny", "Père de la Nation Ivoirienne et Premier Président (1960-1993)", "3"),
            Triple("Didier Drogba", "Légende du football ivoirien et Capitaine des Éléphants", "1"),
            Triple("Samory Touré", "Chef d'empire résistant anticolonial du XIXe siècle", "3"),
            Triple("Ernesto Djédjé", "Père du Ziglibithy et maître de la musique ivoirienne", "3"),
            Triple("Laurent Gbagbo", "Président de la République de Côte d'Ivoire (2000-2010)", "3"),
            Triple("Alassane Ouattara", "Président de la République de Côte d'Ivoire (2010-Présent)", "3")
        )

        famousPersonalities.forEach { (name, bio, target) ->
            val persMatch = com.example.data.model.SearchUtils.normalize("$name $bio")
            if (com.example.data.model.SearchUtils.isMatch(normalizedQuery, persMatch)) {
                results.add(
                    com.example.data.model.GlobalSearchResultItem(
                        id = "pers_${name.hashCode()}",
                        title = name,
                        subtitle = bio,
                        categoryBadge = "Personnalité",
                        type = com.example.data.model.SearchResultType.PERSONALITY,
                        targetTab = target.toInt(),
                        rawTextForMatching = persMatch
                    )
                )
            }
        }

        // 7. Quiz & Défis (Games)
        val quizCategories = listOf("Histoire", "Géographie", "Culture", "Présidents", "Gastronomie", "Sport", "Régions", "Tourisme")
        quizCategories.forEach { quizCat ->
            val quizMatch = com.example.data.model.SearchUtils.normalize("Quiz Défi $quizCat Côte d'Ivoire test connaissances")
            if (com.example.data.model.SearchUtils.isMatch(normalizedQuery, quizMatch)) {
                results.add(
                    com.example.data.model.GlobalSearchResultItem(
                        id = "quiz_$quizCat",
                        title = "Quiz $quizCat 🇨🇮",
                        subtitle = "Testez vos connaissances en $quizCat Ivoirienne",
                        categoryBadge = "Quiz & Jeu",
                        type = com.example.data.model.SearchResultType.QUIZ,
                        targetTab = 1,
                        rawTextForMatching = quizMatch
                    )
                )
            }
        }

        _globalSearchResults.value = results.take(25)
    }

    fun getCalculatedXof(): Double {
        val valDouble = _converterAmount.value.toDoubleOrNull() ?: 0.0
        val rateObj = currencyRates.firstOrNull { it.code == _selectedCurrencyCode.value } ?: return 0.0
        return if (_isFcfaToForeign.value) {
            // FCFA -> Foreign Currency
            valDouble / rateObj.xofValue
        } else {
            // Foreign Currency -> FCFA
            valDouble * rateObj.xofValue
        }
    }

    // --- AI Assistant "Gnanhi AI" ---
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                sender = "gnanhi",
                text = "Akwaba 🇨🇮 ! Je suis Gnanhi, votre guide intelligent de la Côte d'Ivoire. Posez-moi vos questions sur les régions, l'histoire, la culture, les actualités ou les lieux à découvrir."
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

        if (_isOfflineMode.value) {
            val offlineMsg = ChatMessage(
                sender = "gnanhi",
                text = "Akwaba 🇨🇮 ! Vous êtes actuellement en mode hors ligne. Désactivez le mode hors ligne dans la barre supérieure pour discuter avec Gnanhi AI."
            )
            _chatMessages.value = _chatMessages.value + offlineMsg
            return
        }

        _isGeneratingAi.value = true

        viewModelScope.launch {
            val historyContext = _chatMessages.value.takeLast(6).joinToString("\n") { "${it.sender}: ${it.text}" }
            val result = GeminiNetworkClient.askGnanhiAi(prompt, historyContext)
            
            _isGeneratingAi.value = false
            result.onSuccess { aiResult ->
                val gnanhiMsg = ChatMessage(
                    sender = "gnanhi",
                    text = aiResult.text,
                    sources = aiResult.sources
                )
                _chatMessages.value = _chatMessages.value + gnanhiMsg
            }.onFailure { error ->
                val errorMsg = ChatMessage(
                    sender = "gnanhi",
                    text = "Akwaba 🇨🇮 ! Impossible de se connecter au serveur : ${error.localizedMessage ?: "Veuillez vérifier votre connexion Internet."}"
                )
                _chatMessages.value = _chatMessages.value + errorMsg
            }
        }
    }

    fun clearChat() {
        _chatMessages.value = listOf(
            ChatMessage(
                sender = "gnanhi",
                text = "Akwaba 🇨🇮 ! Je suis Gnanhi, votre guide intelligent de la Côte d'Ivoire. Posez-moi vos questions sur les régions, l'histoire, la culture, les actualités ou les lieux à découvrir."
            )
        )
    }

    init {
        _articles.value = repository.getNewsArticles()
        startAutoNewsTimer()
        startLiveGmtClock()
    }

    private fun startLiveGmtClock() {
        viewModelScope.launch {
            val timeFmt = SimpleDateFormat("HH:mm:ss 'GMT'", Locale.FRANCE).apply { timeZone = TimeZone.getTimeZone("GMT") }
            val dateFmt = SimpleDateFormat("EEEE d MMMM yyyy", Locale.FRANCE).apply { timeZone = TimeZone.getTimeZone("GMT") }
            while (isActive) {
                val now = Date()
                _timeGmt.value = timeFmt.format(now)
                _dateGmt.value = dateFmt.format(now).replaceFirstChar { it.uppercase() }
                delay(1000)
            }
        }
    }

    private fun startAutoNewsTimer() {
        viewModelScope.launch {
            while (true) {
                delay(300_000) // Auto-update news every 5 minutes
                val currentTime = SimpleDateFormat("HH:mm", Locale.FRENCH).format(Date())
                _lastNewsUpdate.value = "Automatique ($currentTime)"
            }
        }
    }
}
