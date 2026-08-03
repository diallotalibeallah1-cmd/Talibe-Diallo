package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.NightlightRound
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.CityWeather
import com.example.data.model.CurrencyRate
import com.example.data.model.EmergencyContact
import com.example.data.model.PublicHoliday
import com.example.ui.theme.IvoirienGreen
import com.example.ui.theme.IvoirienOrange

enum class ActiveSubScreen {
    NONE, WEATHER, CURRENCY, HOLIDAYS, EMERGENCY, SETTINGS, ABOUT, SUPPORT, RATING
}

data class ServiceHubItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconEmoji: String,
    val iconVector: ImageVector,
    val badgeText: String? = null,
    val subScreen: ActiveSubScreen
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoreServicesScreen(
    timeGmt: String,
    dateGmt: String,
    weatherList: List<CityWeather>,
    selectedWeatherCity: CityWeather,
    weatherSearchQuery: String,
    isDetectingLocation: Boolean,
    currencyRates: List<CurrencyRate>,
    converterAmount: String,
    selectedCurrencyCode: String,
    isFcfaToForeign: Boolean,
    calculatedAmount: Double,
    isRefreshingRates: Boolean,
    lastRatesUpdate: String,
    publicHolidays: List<PublicHoliday>,
    emergencyContacts: List<EmergencyContact>,
    isDarkMode: Boolean,
    notificationsEnabled: Boolean,
    textSizeMode: String,
    userProfileName: String = "Citoyen Ivoirien 225",
    userAvatarEmoji: String = "🦁",
    appLanguage: String = "Français",
    themeMode: String = "Sombre",
    locationPermissionEnabled: Boolean = true,
    dataSharingEnabled: Boolean = false,
    readHistoryCount: Int = 18,
    isLoggedIn: Boolean = true,
    currentUserEmail: String = "diallotalibeallah1@gmail.com",
    currentUserName: String = "Talibe Diallo",
    authProvider: String = "Google",
    notificationsBreakingNews: Boolean = true,
    notificationsGameChallenges: Boolean = true,
    notificationsNewStories: Boolean = true,
    isOfflineMode: Boolean = false,
    onSetConverterAmount: (String) -> Unit,
    onSetCurrencyCode: (String) -> Unit,
    onToggleConversionDirection: () -> Unit,
    onRefreshRates: () -> Unit,
    onSelectWeatherCity: (CityWeather) -> Unit,
    onSetWeatherSearchQuery: (String) -> Unit,
    onDetectUserLocation: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onToggleNotifications: () -> Unit,
    onSetTextSizeMode: (String) -> Unit,
    onSetUserProfileName: (String) -> Unit = {},
    onSetUserAvatarEmoji: (String) -> Unit = {},
    onSetAppLanguage: (String) -> Unit = {},
    onSetThemeMode: (String) -> Unit = {},
    onToggleLocationPermission: () -> Unit = {},
    onToggleDataSharing: () -> Unit = {},
    onClearReadHistory: () -> Unit = {},
    onOpenAuthSheet: () -> Unit = {},
    onToggleNotifyBreakingNews: () -> Unit = {},
    onToggleNotifyGameChallenges: () -> Unit = {},
    onToggleNotifyNewStories: () -> Unit = {},
    onToggleOfflineMode: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    var activeSubScreen by remember { mutableStateOf(ActiveSubScreen.NONE) }
    var ratingStars by remember { mutableStateOf(5) }
    var ratingComment by remember { mutableStateOf("") }
    var showRatingSubmittedDialog by remember { mutableStateOf(false) }

    var supportMessage by remember { mutableStateOf("") }
    var showSupportSubmittedDialog by remember { mutableStateOf(false) }
    var showWhatsAppNotInstalledDialog by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showResetDataConfirmDialog by remember { mutableStateOf(false) }
    var editingProfileName by remember(userProfileName) { mutableStateOf(userProfileName) }

    var copyNoticeNumber by remember { mutableStateOf<String?>(null) }
    var cacheClearedNotice by remember { mutableStateOf(false) }

    val launchWhatsAppSupport = {
        val phoneNumber = "2250702437747"
        val defaultText = "Bonjour, je vous contacte depuis l'application. J'ai besoin d'assistance."
        try {
            val encodedMsg = Uri.encode(defaultText)
            val whatsappUri = Uri.parse("https://api.whatsapp.com/send?phone=$phoneNumber&text=$encodedMsg")
            val intent = Intent(Intent.ACTION_VIEW, whatsappUri).apply {
                setPackage("com.whatsapp")
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            try {
                val encodedMsg = Uri.encode(defaultText)
                val whatsappUri = Uri.parse("https://api.whatsapp.com/send?phone=$phoneNumber&text=$encodedMsg")
                val intent = Intent(Intent.ACTION_VIEW, whatsappUri)
                context.startActivity(intent)
            } catch (e2: Exception) {
                showWhatsAppNotInstalledDialog = true
            }
        }
    }

    val serviceItems = remember {
        listOf(
            ServiceHubItem(
                id = "weather",
                title = "Météo Nationale",
                subtitle = "Prévisions 7 jours & villes de Côte d'Ivoire",
                iconEmoji = "🌤️",
                iconVector = Icons.Default.WbSunny,
                badgeText = "${selectedWeatherCity.cityName} • ${selectedWeatherCity.tempCelsius}°C",
                subScreen = ActiveSubScreen.WEATHER
            ),
            ServiceHubItem(
                id = "currency",
                title = "Convertisseur Devises",
                subtitle = "Taux de change FCFA vers EUR, USD, GBP...",
                iconEmoji = "💱",
                iconVector = Icons.Default.CurrencyExchange,
                badgeText = "BCEAO Direct",
                subScreen = ActiveSubScreen.CURRENCY
            ),
            ServiceHubItem(
                id = "holidays",
                title = "Jours Fériés CI",
                subtitle = "Calendrier officiel des fêtes nationales & religieuses",
                iconEmoji = "📅",
                iconVector = Icons.Default.CalendarMonth,
                badgeText = "${publicHolidays.count { !it.isPassed }} à venir",
                subScreen = ActiveSubScreen.HOLIDAYS
            ),
            ServiceHubItem(
                id = "emergency",
                title = "Numéros d'Urgence",
                subtitle = "SAMU, Pompiers, Police, CIE, SODECI...",
                iconEmoji = "📞",
                iconVector = Icons.Default.Call,
                badgeText = "Secours 24/7",
                subScreen = ActiveSubScreen.EMERGENCY
            ),
            ServiceHubItem(
                id = "settings",
                title = "Paramètres Utilisateur",
                subtitle = "Profil, langue, thème, notifications & cache",
                iconEmoji = "⚙️",
                iconVector = Icons.Default.Settings,
                badgeText = "Nouveau",
                subScreen = ActiveSubScreen.SETTINGS
            ),
            ServiceHubItem(
                id = "support",
                title = "Support WhatsApp Direct",
                subtitle = "Assistance instantanée au +225 0702437747",
                iconEmoji = "💬",
                iconVector = Icons.Default.Call,
                badgeText = "+225 0702437747",
                subScreen = ActiveSubScreen.NONE
            ),
            ServiceHubItem(
                id = "about",
                title = "À Propos de l'Application",
                subtitle = "Ivoirienne App v2.5 Édition Prestige",
                iconEmoji = "ℹ️",
                iconVector = Icons.Default.Info,
                badgeText = "v2.5",
                subScreen = ActiveSubScreen.ABOUT
            ),
            ServiceHubItem(
                id = "rating",
                title = "Noter l'Application",
                subtitle = "Donnez votre avis sur l'expérience Ivoirienne",
                iconEmoji = "⭐",
                iconVector = Icons.Default.Star,
                badgeText = "5.0 ★",
                subScreen = ActiveSubScreen.RATING
            ),
            ServiceHubItem(
                id = "share",
                title = "Partager l'Application",
                subtitle = "Faites découvrir Ivoirienne App à vos proches",
                iconEmoji = "🔗",
                iconVector = Icons.Default.Share,
                badgeText = null,
                subScreen = ActiveSubScreen.NONE
            )
        )
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Services Pratiques Banner Header
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("services_pratiques_banner"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_abidjan),
                            contentDescription = "Abidjan Sunset",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            contentScale = ContentScale.Crop
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            Color.Black.copy(alpha = 0.88f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.Bottom
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = CircleShape,
                                    color = IvoirienOrange,
                                    modifier = Modifier.size(8.dp)
                                ) {}
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "OUTILS PRATIQUES DU QUOTIDIEN",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 1.sp,
                                        color = IvoirienOrange
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.height(2.dp))

                            Text(
                                text = "Services Pratiques",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 24.sp
                                ),
                                color = Color.White
                            )

                            Text(
                                text = "Météo, Convertisseur FCFA, Jours Fériés, Secours 24/7 & Support Direct",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Section Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Services Pratiques & Outils",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    )

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = IvoirienOrange.copy(alpha = 0.12f)
                    ) {
                        Text(
                            text = "${serviceItems.size} Services",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = IvoirienOrange
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Services Grid (2 Columns or Cards List)
            items(serviceItems.chunked(2)) { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEach { item ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    if (item.id == "share") {
                                        val playStoreUrl = "https://play.google.com/store/apps/details?id=com.aistudio.ivoirienne.app"
                                        val shareText = "Retrouvez toute la Côte d'Ivoire en une seule application : Dépêches en direct, Météo 7 jours, Convertisseur FCFA BCEAO, Carte des 31 Régions, Histoire & Assistant IA Gnanhi !\n\nTéléchargez l'application Ivoirienne sur le Google Play Store :\n$playStoreUrl"
                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_SUBJECT, "L'Heure Ivoirienne - Dépêches & Services CI")
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(shareIntent, "Partager Ivoirienne via"))
                                    } else if (item.id == "support") {
                                        launchWhatsAppSupport()
                                    } else {
                                        activeSubScreen = item.subScreen
                                    }
                                }
                                .testTag("hub_card_${item.id}"),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                        modifier = Modifier.size(42.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(text = item.iconEmoji, fontSize = 22.sp)
                                        }
                                    }

                                    item.badgeText?.let { badge ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = IvoirienGreen.copy(alpha = 0.12f)
                                        ) {
                                            Text(
                                                text = badge,
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 10.sp,
                                                    color = IvoirienGreen
                                                ),
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = item.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }

                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(60.dp))
            }
        }

        // ==========================================
        // SUB-SCREEN 1: ENHANCED WEATHER SHEET
        // ==========================================
        if (activeSubScreen == ActiveSubScreen.WEATHER) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { activeSubScreen = ActiveSubScreen.NONE },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🌤️", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Météo Nationale Côte d'Ivoire",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        IconButton(onClick = { activeSubScreen = ActiveSubScreen.NONE }) {
                            Icon(Icons.Default.Close, contentDescription = "Fermer")
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Location Auto-Detect Button & Search Field
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = weatherSearchQuery,
                            onValueChange = onSetWeatherSearchQuery,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("weather_city_search_input"),
                            placeholder = { Text("Rechercher une ville...") },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = IvoirienOrange) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )

                        Button(
                            onClick = onDetectUserLocation,
                            enabled = !isDetectingLocation,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange)
                        ) {
                            if (isDetectingLocation) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), color = Color.White, strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Default.MyLocation, contentDescription = "Détecter ma position", tint = Color.White)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Cities Quick Selection Row
                    val filteredCities = remember(weatherList, weatherSearchQuery) {
                        if (weatherSearchQuery.isBlank()) weatherList
                        else weatherList.filter { it.cityName.contains(weatherSearchQuery, ignoreCase = true) || it.region.contains(weatherSearchQuery, ignoreCase = true) }
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(filteredCities) { city ->
                            val isSelected = city.cityName == selectedWeatherCity.cityName
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) IvoirienOrange else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                modifier = Modifier.clickable { onSelectWeatherCity(city) }
                            ) {
                                Text(
                                    text = "${city.cityName} (${city.tempCelsius}°C)",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                    ),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Selected City Main Hero Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f))
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = selectedWeatherCity.cityName,
                                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                    Text(
                                        text = selectedWeatherCity.region,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                    )
                                }

                                Text(
                                    text = "${selectedWeatherCity.tempCelsius}°C",
                                    style = MaterialTheme.typography.headlineLarge.copy(
                                        fontWeight = FontWeight.Black,
                                        fontSize = 42.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "☁️ ${selectedWeatherCity.condition}",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Weather Metrics Grid (Ressenti, Humidité, Vent, Pluie, Lever, Coucher)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                MetricBox("Ressentie", "${selectedWeatherCity.feelsLikeCelsius}°C", "🌡️")
                                MetricBox("Humidité", "${selectedWeatherCity.humidityPercent}%", "💧")
                                MetricBox("Vent", "${selectedWeatherCity.windKmH} km/h (${selectedWeatherCity.windDirection})", "💨")
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                MetricBox("Risque Pluie", "${selectedWeatherCity.rainRiskPercent}%", "🌧️")
                                MetricBox("Lever Soleil", selectedWeatherCity.sunriseTime, "🌅")
                                MetricBox("Coucher Soleil", selectedWeatherCity.sunsetTime, "🌇")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // 7-Day Forecast Section
                    Text(
                        text = "📅 Prévisions sur 7 Jours",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    selectedWeatherCity.weeklyForecast.forEach { dayForecast ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.width(130.dp)
                                ) {
                                    Text(text = dayForecast.iconEmoji, fontSize = 22.sp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = dayForecast.dayName,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                        )
                                        Text(
                                            text = dayForecast.dateText,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Text(
                                    text = dayForecast.condition,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (dayForecast.rainRiskPercent > 30) {
                                        Text(
                                            text = "🌧️ ${dayForecast.rainRiskPercent}% ",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.Blue
                                        )
                                    }
                                    Text(
                                        text = "${dayForecast.minTemp}° / ${dayForecast.maxTemp}°C",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }

        // ==========================================
        // SUB-SCREEN 2: ENHANCED CURRENCY CONVERTER
        // ==========================================
        if (activeSubScreen == ActiveSubScreen.CURRENCY) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            var currencySearchQuery by remember { mutableStateOf("") }

            ModalBottomSheet(
                onDismissRequest = { activeSubScreen = ActiveSubScreen.NONE },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "💱", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Convertisseur Devises FCFA",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        IconButton(onClick = { activeSubScreen = ActiveSubScreen.NONE }) {
                            Icon(Icons.Default.Close, contentDescription = "Fermer")
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = lastRatesUpdate,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        TextButton(
                            onClick = onRefreshRates,
                            enabled = !isRefreshingRates
                        ) {
                            if (isRefreshingRates) {
                                CircularProgressIndicator(modifier = Modifier.size(14.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Actualiser les taux", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Conversion Direction Switcher Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val selectedRate = currencyRates.firstOrNull { it.code == selectedCurrencyCode }
                            Column {
                                Text(
                                    text = if (isFcfaToForeign) "Conversion : FCFA ➔ ${selectedRate?.code ?: "EUR"}" else "Conversion : ${selectedRate?.code ?: "EUR"} ➔ FCFA",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = IvoirienOrange)
                                )
                                Text(
                                    text = "1 ${selectedRate?.code ?: "EUR"} = ${selectedRate?.xofValue ?: 655.957} FCFA (XOF)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            IconButton(
                                onClick = onToggleConversionDirection,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(IvoirienOrange)
                            ) {
                                Icon(Icons.Default.SwapHoriz, contentDescription = "Inverser la conversion", tint = Color.White)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Input Field & Selected Currency Display
                    Text(
                        text = if (isFcfaToForeign) "Montant en Francs CFA (XOF) :" else "Montant en ${selectedCurrencyCode} :",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = converterAmount,
                        onValueChange = onSetConverterAmount,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("currency_amount_input"),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        leadingIcon = {
                            Text(
                                text = if (isFcfaToForeign) "🇨🇮 XOF" else currencyRates.firstOrNull { it.code == selectedCurrencyCode }?.flagEmoji ?: "🌐",
                                fontSize = 16.sp,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Conversion Result Card
                    val curRate = currencyRates.firstOrNull { it.code == selectedCurrencyCode }
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = IvoirienGreen.copy(alpha = 0.12f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "ÉQUIVALENT ESTIMÉ :",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = IvoirienGreen)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            val resultFormatted = String.format(java.util.Locale.FRANCE, "%,.2f", calculatedAmount)
                            Text(
                                text = if (isFcfaToForeign) "$resultFormatted ${curRate?.symbol ?: "€"}" else "$resultFormatted FCFA",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    color = IvoirienGreen,
                                    fontSize = 32.sp
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Currency Filter & Selector
                    Text(
                        text = "Sélectionner la devise de conversion :",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = currencySearchQuery,
                        onValueChange = { currencySearchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Rechercher une devise (EUR, USD, CAD, NGN...)") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    val filteredCurrencies = remember(currencyRates, currencySearchQuery) {
                        if (currencySearchQuery.isBlank()) currencyRates
                        else currencyRates.filter { it.currencyName.contains(currencySearchQuery, ignoreCase = true) || it.code.contains(currencySearchQuery, ignoreCase = true) }
                    }

                    filteredCurrencies.forEach { rate ->
                        val isSelected = rate.code == selectedCurrencyCode
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { onSetCurrencyCode(rate.code) },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) IvoirienOrange.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(text = rate.flagEmoji, fontSize = 24.sp)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = "${rate.currencyName} (${rate.code})",
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                        )
                                        Text(
                                            text = "1 ${rate.code} = ${rate.xofValue} FCFA",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                RadioButton(
                                    selected = isSelected,
                                    onClick = { onSetCurrencyCode(rate.code) },
                                    colors = RadioButtonDefaults.colors(selectedColor = IvoirienOrange)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }

        // ==========================================
        // SUB-SCREEN 3: PUBLIC HOLIDAYS SHEET
        // ==========================================
        if (activeSubScreen == ActiveSubScreen.HOLIDAYS) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { activeSubScreen = ActiveSubScreen.NONE },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "📅", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Jours Fériés en Côte d'Ivoire",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        IconButton(onClick = { activeSubScreen = ActiveSubScreen.NONE }) {
                            Icon(Icons.Default.Close, contentDescription = "Fermer")
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Calendrier officiel des fêtes nationales, civiles et religieuses (Année 2026).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    publicHolidays.forEach { holiday ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = if (holiday.category == "National") IvoirienOrange.copy(alpha = 0.15f) else IvoirienGreen.copy(alpha = 0.15f)
                                        ) {
                                            Text(
                                                text = holiday.category,
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (holiday.category == "National") IvoirienOrange else IvoirienGreen
                                                ),
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(8.dp))

                                        Text(
                                            text = "${holiday.dateText} (${holiday.dayOfWeek})",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = holiday.name,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )

                                    Spacer(modifier = Modifier.height(2.dp))

                                    Text(
                                        text = holiday.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (holiday.isPassed) MaterialTheme.colorScheme.surfaceVariant else IvoirienOrange
                                ) {
                                    Text(
                                        text = if (holiday.isPassed) "Passé" else "À venir",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (holiday.isPassed) MaterialTheme.colorScheme.onSurfaceVariant else Color.White
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }

        // ==========================================
        // SUB-SCREEN 4: EMERGENCY CONTACTS SHEET
        // ==========================================
        if (activeSubScreen == ActiveSubScreen.EMERGENCY) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { activeSubScreen = ActiveSubScreen.NONE },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "📞", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Numéros d'Urgence en Côte d'Ivoire",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        IconButton(onClick = { activeSubScreen = ActiveSubScreen.NONE }) {
                            Icon(Icons.Default.Close, contentDescription = "Fermer")
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Numéros d'assistance directe et d'urgence accessibles 24h/24 et 7j/7.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    emergencyContacts.forEach { contact ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(text = contact.iconEmoji, fontSize = 28.sp)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = contact.serviceName,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = contact.description,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = IvoirienOrange
                                            ) {
                                                Text(
                                                    text = "N° Court : ${contact.shortCode}",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = Color.White),
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(onClick = {
                                        clipboardManager.setText(AnnotatedString(contact.shortCode))
                                        copyNoticeNumber = contact.shortCode
                                    }) {
                                        Icon(
                                            imageVector = if (copyNoticeNumber == contact.shortCode) Icons.Default.Check else Icons.Default.ContentCopy,
                                            contentDescription = "Copier le numéro"
                                        )
                                    }

                                    Button(
                                        onClick = {
                                            val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contact.shortCode.replace(" ", "")}"))
                                            context.startActivity(callIntent)
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = IvoirienGreen),
                                        modifier = Modifier.padding(start = 4.dp)
                                    ) {
                                        Icon(Icons.Default.Phone, contentDescription = "Appeler", tint = Color.White, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Appeler", color = Color.White, style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }

        // ==========================================
        // SUB-SCREEN 5: SETTINGS SHEET
        // ==========================================
        if (activeSubScreen == ActiveSubScreen.SETTINGS) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { activeSubScreen = ActiveSubScreen.NONE },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = IvoirienOrange.copy(alpha = 0.15f),
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = "⚙️", fontSize = 20.sp)
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Paramètres de l'Application",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = "Personnalisation, profil & préférences",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        IconButton(onClick = { activeSubScreen = ActiveSubScreen.NONE }) {
                            Icon(Icons.Default.Close, contentDescription = "Fermer")
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // SECTION 1: PROFIL UTILISATEUR & AUTHENTIFICATION
                    Text(
                        text = "COMPTE & AUTHENTIFICATION",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = IvoirienOrange.copy(alpha = 0.2f),
                                    modifier = Modifier.size(52.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = userAvatarEmoji, fontSize = 26.sp)
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isLoggedIn) currentUserName else "Utilisateur non connecté",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                    Text(
                                        text = if (isLoggedIn) "$currentUserEmail • Connecté via $authProvider" else "Connectez-vous pour sauvegarder votre profil",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            OutlinedButton(
                                onClick = { onOpenAuthSheet() },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = IvoirienOrange
                                )
                            ) {
                                Text(
                                    text = if (isLoggedIn) "Gérer mon compte / Déconnexion" else "Connexion Google / E-mail",
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Choisir un avatar emoji :",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                listOf("🦁", "🇨🇮", "🐘", "👑", "⚽", "🌴", "🦅").forEach { emoji ->
                                    val isSel = userAvatarEmoji == emoji
                                    Surface(
                                        shape = CircleShape,
                                        color = if (isSel) IvoirienOrange else MaterialTheme.colorScheme.surfaceVariant,
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clickable { onSetUserAvatarEmoji(emoji) }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(text = emoji, fontSize = 18.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SECTION 2: LANGUE DE L'APPLICATION
                    Text(
                        text = "LANGUE DE L'APPLICATION",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf("Français" to "🇫🇷", "English" to "🇬🇧", "Dioula" to "🇨🇮", "Baoulé" to "🇨🇮").forEach { (lang, flag) ->
                                    val isSel = appLanguage == lang
                                    Button(
                                        onClick = { onSetAppLanguage(lang) },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (isSel) IvoirienOrange else MaterialTheme.colorScheme.surfaceVariant
                                        ),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(text = flag, fontSize = 16.sp)
                                            Text(
                                                text = lang,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SECTION 3: THÈME VISUEL & TEXTE
                    Text(
                        text = "THÈME VISUEL & AFFICHAGE",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Mode d'affichage",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "L'application est optimisée avec des tons gris foncé premium pour préserver votre batterie et vos yeux.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(
                                    "Sombre" to "🌙 Premium Dark",
                                    "Clair" to "☀️ Mode Jour",
                                    "Auto" to "⚙️ Système"
                                ).forEach { (mode, label) ->
                                    val isSel = themeMode == mode || (mode == "Sombre" && isDarkMode)
                                    Button(
                                        onClick = {
                                            onSetThemeMode(mode)
                                            if (mode == "Sombre" && !isDarkMode) onToggleDarkMode()
                                            else if (mode == "Clair" && isDarkMode) onToggleDarkMode()
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (isSel) IvoirienOrange else MaterialTheme.colorScheme.surfaceVariant
                                        ),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "Taille du texte des articles",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf("Compact", "Normal", "Grand").forEach { mode ->
                                    val isSel = textSizeMode == mode
                                    Button(
                                        onClick = { onSetTextSizeMode(mode) },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (isSel) IvoirienOrange else MaterialTheme.colorScheme.surfaceVariant
                                        ),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = mode,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SECTION 4: NOTIFICATIONS & ALERTES PAR CATÉGORIE
                    Text(
                        text = "NOTIFICATIONS PAR CATÉGORIE",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // 1. Grandes actualités
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Grandes Actualités", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "Dépêches urgentes & informations majeures en Côte d'Ivoire", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Switch(
                                    checked = notificationsBreakingNews,
                                    onCheckedChange = { onToggleNotifyBreakingNews() },
                                    colors = SwitchDefaults.colors(checkedThumbColor = IvoirienGreen)
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(10.dp))

                            // 2. Nouveaux défis de jeux
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Nouveaux Défis de Jeux", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "Nouveaux quiz, duels chrono et badges à débloquer", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Switch(
                                    checked = notificationsGameChallenges,
                                    onCheckedChange = { onToggleNotifyGameChallenges() },
                                    colors = SwitchDefaults.colors(checkedThumbColor = IvoirienGreen)
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(10.dp))

                            // 3. Nouvelles histoires
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Nouvelles Histoires & Culture", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "Récits historiques, épopées des royaumes & traditions", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Switch(
                                    checked = notificationsNewStories,
                                    onCheckedChange = { onToggleNotifyNewStories() },
                                    colors = SwitchDefaults.colors(checkedThumbColor = IvoirienGreen)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SECTION 5: MODE HORS CONNEXION & CACHE LOCAL
                    Text(
                        text = "MODE HORS CONNEXION & CACHE LOCAL",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Mode Hors Ligne (Lecture du Cache)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "Consulter les histoires, quiz et actualités mises en cache sans connexion Internet", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Switch(
                                    checked = isOfflineMode,
                                    onCheckedChange = { onToggleOfflineMode() },
                                    colors = SwitchDefaults.colors(checkedThumbColor = IvoirienOrange)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SECTION 5: CONFIDENTIALITÉ & PERMISSIONS
                    Text(
                        text = "CONFIDENTIALITÉ & LOCALISATION",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Localisation GPS Météo", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "Détecter la ville automatiquement pour le temps qu'il fait", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Switch(
                                    checked = locationPermissionEnabled,
                                    onCheckedChange = { onToggleLocationPermission() },
                                    colors = SwitchDefaults.colors(checkedThumbColor = IvoirienOrange)
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Partage Anonyme de Qualité", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "Aider à améliorer l'application de façon confidentielle", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Switch(
                                    checked = dataSharingEnabled,
                                    onCheckedChange = { onToggleDataSharing() },
                                    colors = SwitchDefaults.colors(checkedThumbColor = IvoirienOrange)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SECTION 6: CACHE, HISTORIQUE & NETTOYAGE
                    Text(
                        text = "STOCKAGE, CACHE & HISTORIQUE",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Historique de Lecture", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "$readHistoryCount articles consultés en mémoire", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }

                                OutlinedButton(
                                    onClick = { onClearReadHistory() },
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Vider", style = MaterialTheme.typography.labelSmall)
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Cache Temporaire", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "18.4 Mo d'images & données récents", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }

                                OutlinedButton(
                                    onClick = { cacheClearedNotice = true },
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(if (cacheClearedNotice) "Vidé !" else "Nettoyer", style = MaterialTheme.typography.labelSmall)
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Button(
                                onClick = { showResetDataConfirmDialog = true },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer, contentColor = MaterialTheme.colorScheme.onErrorContainer)
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Réinitialiser les données locales", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SECTION 7: DOCUMENTS LÉGAUX & À PROPOS
                    Text(
                        text = "INFORMATIONS & DOCUMENTS LÉGAUX",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = IvoirienOrange
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column {
                            ListItem(
                                headlineContent = { Text("À propos de l'application", style = MaterialTheme.typography.titleSmall) },
                                leadingContent = { Text("ℹ️", fontSize = 20.sp) },
                                trailingContent = { Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(20.dp)) },
                                modifier = Modifier.clickable {
                                    activeSubScreen = ActiveSubScreen.ABOUT
                                }
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                            ListItem(
                                headlineContent = { Text("Conditions d'utilisation (CGU)", style = MaterialTheme.typography.titleSmall) },
                                leadingContent = { Text("📄", fontSize = 20.sp) },
                                trailingContent = { Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(20.dp)) },
                                modifier = Modifier.clickable { showTermsDialog = true }
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                            ListItem(
                                headlineContent = { Text("Politique de confidentialité", style = MaterialTheme.typography.titleSmall) },
                                leadingContent = { Text("🔒", fontSize = 20.sp) },
                                trailingContent = { Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(20.dp)) },
                                modifier = Modifier.clickable { showPrivacyDialog = true }
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                            ListItem(
                                headlineContent = { Text("Support Client WhatsApp (+225 0702437747)", style = MaterialTheme.typography.titleSmall) },
                                leadingContent = { Text("💬", fontSize = 20.sp) },
                                trailingContent = { Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(20.dp)) },
                                modifier = Modifier.clickable { launchWhatsAppSupport() }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "🇨🇮 Ivoirienne App • Version 2.5 Prestige",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Édition Premium Cote d'Ivoire • Build 2026",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }

        // ==========================================
        // SUB-SCREEN 6: ABOUT DIALOG
        // ==========================================
        if (activeSubScreen == ActiveSubScreen.ABOUT) {
            AlertDialog(
                onDismissRequest = { activeSubScreen = ActiveSubScreen.NONE },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "🇨🇮", fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Ivoirienne App v2.5", fontWeight = FontWeight.Bold)
                    }
                },
                text = {
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        Text(
                            text = "L'application mobile de référence pour suivre toute l'actualité en direct de Côte d'Ivoire, explorer les 31 régions, réviser l'histoire nationale et accéder à des services pratiques au quotidien.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "• Version : 2.5 (Édition Prestige)\n• Design System : Slate Grey & Palette Ivoirienne (Orange, Blanc, Vert)\n• Assistant IA : Gnanhi AI (Gemini 2.5 Flash)\n• Sources d'info : AIP, RTI Info, Abidjan.net, Fraternité Matin, APA News, BBC Afrique, RFI, Jeune Afrique, Reuters\n• Taux de Change : BCEAO Officiel",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { activeSubScreen = ActiveSubScreen.NONE },
                        colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange)
                    ) {
                        Text("Fermer", color = Color.White)
                    }
                }
            )
        }

        // ==========================================
        // SUB-SCREEN 8: RATING DIALOG
        // ==========================================
        if (activeSubScreen == ActiveSubScreen.RATING) {
            AlertDialog(
                onDismissRequest = { activeSubScreen = ActiveSubScreen.NONE },
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Text(text = "⭐", fontSize = 32.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Noter l'Application", fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    }
                },
                text = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Aimez-vous l'expérience Ivoirienne App ?",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            (1..5).forEach { star ->
                                Icon(
                                    imageVector = if (star <= ratingStars) Icons.Filled.Star else Icons.Outlined.Star,
                                    contentDescription = "Star $star",
                                    tint = IvoirienOrange,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clickable { ratingStars = star }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = ratingComment,
                            onValueChange = { ratingComment = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Laissez un avis facultatif...") },
                            minLines = 2,
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            showRatingSubmittedDialog = true
                            activeSubScreen = ActiveSubScreen.NONE
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange)
                    ) {
                        Text("Soumettre ma note", color = Color.White)
                    }
                }
            )
        }

        // Dialog: WhatsApp Not Installed Fallback
        if (showWhatsAppNotInstalledDialog) {
            AlertDialog(
                onDismissRequest = { showWhatsAppNotInstalledDialog = false },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "💬", fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "WhatsApp Requis", fontWeight = FontWeight.Bold)
                    }
                },
                text = {
                    Column {
                        Text(
                            text = "L'application WhatsApp est nécessaire pour contacter directement l'assistance client.\n\nNuméro de support officiel :",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = "+225 0702437747",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = IvoirienGreen,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                },
                confirmButton = {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                clipboardManager.setText(AnnotatedString("+2250702437747"))
                                copyNoticeNumber = "+225 0702437747 copié !"
                                showWhatsAppNotInstalledDialog = false
                            },
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Copier")
                        }

                        Button(
                            onClick = {
                                val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+2250702437747"))
                                context.startActivity(callIntent)
                                showWhatsAppNotInstalledDialog = false
                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = IvoirienGreen)
                        ) {
                            Text("Appeler", color = Color.White)
                        }
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showWhatsAppNotInstalledDialog = false }) {
                        Text("Fermer")
                    }
                }
            )
        }

        // Dialog: Terms of Service
        if (showTermsDialog) {
            AlertDialog(
                onDismissRequest = { showTermsDialog = false },
                title = { Text("Conditions d'Utilisation", fontWeight = FontWeight.Bold) },
                text = {
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        Text(
                            text = "Bienvenue sur Ivoirienne App.\n\nEn utilisant cette application, vous acceptez les conditions suivantes :\n" +
                                    "1. Utilisation Personnelle : L'application est destinée à un usage d'information privée et non commerciale.\n" +
                                    "2. Exactitude des Informations : Les actualités sont consolidées en temps réel à partir de sources publiques officielles (AIP, RTI Info, etc.).\n" +
                                    "3. Services Financiers & Météo : Les taux de change et bulletins météo sont fournis à titre indicatif selon les données officielles de la BCEAO et des stations locales.\n" +
                                    "4. Respect de la Communauté : Tout abus d'utilisation ou sollicitation indue auprès du support pourra entraîner un blocage de l'accès.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { showTermsDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange)
                    ) {
                        Text("J'ai compris", color = Color.White)
                    }
                }
            )
        }

        // Dialog: Privacy Policy
        if (showPrivacyDialog) {
            AlertDialog(
                onDismissRequest = { showPrivacyDialog = false },
                title = { Text("Politique de Confidentialité", fontWeight = FontWeight.Bold) },
                text = {
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        Text(
                            text = "Ivoirienne App accorde une importance capitale au respect de votre vie privée :\n\n" +
                                    "• Aucune donnée personnelle nominative n'est collectée sans votre accord explicite.\n" +
                                    "• La géolocalisation est uniquement utilisée localement sur votre appareil pour détecter la ville météo.\n" +
                                    "• Vos articles enregistrés et préférences sont stockés de façon 100% sécurisée sur la mémoire interne de votre téléphone.\n" +
                                    "• Vous disposez à tout moment de l'option de réinitialiser l'ensemble des données dans les paramètres.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { showPrivacyDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange)
                    ) {
                        Text("Accepter", color = Color.White)
                    }
                }
            )
        }

        // Dialog: Reset Data Confirm
        if (showResetDataConfirmDialog) {
            AlertDialog(
                onDismissRequest = { showResetDataConfirmDialog = false },
                title = { Text("Réinitialiser l'application ?", fontWeight = FontWeight.Bold) },
                text = { Text("Êtes-vous sûr de vouloir vider le cache, l'historique et vos préférences ? Cette action remettra l'application à neuf.") },
                confirmButton = {
                    Button(
                        onClick = {
                            onClearReadHistory()
                            cacheClearedNotice = true
                            showResetDataConfirmDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Confirmer", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showResetDataConfirmDialog = false }) {
                        Text("Annuler")
                    }
                }
            )
        }

        // Toast AlertDialogs for Rating/Support Feedback
        if (showRatingSubmittedDialog) {
            AlertDialog(
                onDismissRequest = { showRatingSubmittedDialog = false },
                title = { Text("Merci beaucoup ! 🎉", fontWeight = FontWeight.Bold) },
                text = { Text("Votre note de $ratingStars/5 a bien été enregistrée. Merci de contribuer à faire grandir Ivoirienne App !") },
                confirmButton = {
                    Button(onClick = { showRatingSubmittedDialog = false }, colors = ButtonDefaults.buttonColors(containerColor = IvoirienGreen)) {
                        Text("Super !", color = Color.White)
                    }
                }
            )
        }

        if (showSupportSubmittedDialog) {
            AlertDialog(
                onDismissRequest = { showSupportSubmittedDialog = false },
                title = { Text("Message Envoyé ! 📩", fontWeight = FontWeight.Bold) },
                text = { Text("Merci ! Notre équipe prendra en compte votre message dans les plus brefs délais.") },
                confirmButton = {
                    Button(onClick = { showSupportSubmittedDialog = false }, colors = ButtonDefaults.buttonColors(containerColor = IvoirienGreen)) {
                        Text("Fermer", color = Color.White)
                    }
                }
            )
        }
    }
}

@Composable
private fun MetricBox(label: String, value: String, emoji: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 16.sp)
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(text = value, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
        }
    }
}
