package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.TopAppHeader
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.CultureScreen
import com.example.ui.screens.GnanhiAiScreen
import com.example.ui.screens.NewsScreen
import com.example.ui.screens.RadioScreen
import com.example.ui.screens.WeatherClockScreen
import com.example.ui.theme.IvoirienOrange
import com.example.ui.theme.LHeureIvoirienneTheme
import com.example.ui.viewmodel.MainViewModel

data class NavItem(
    val title: String,
    val icon: ImageVector,
    val tag: String,
    val badgeCount: Int = 0
)

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LHeureIvoirienneTheme {
                LHeureIvoirienneApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun LHeureIvoirienneApp(viewModel: MainViewModel) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val timeGmt by viewModel.currentTimeGmt.collectAsStateWithLifecycle()
    val dateGmt by viewModel.currentDateGmt.collectAsStateWithLifecycle()

    val articles by viewModel.articles.collectAsStateWithLifecycle()
    val savedArticles by viewModel.savedArticles.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedArticle by viewModel.selectedArticle.collectAsStateWithLifecycle()

    val weatherList = viewModel.weatherList
    val currencyRates = viewModel.currencyRates
    val converterAmount by viewModel.converterAmount.collectAsStateWithLifecycle()
    val selectedCurrencyCode by viewModel.selectedCurrencyCode.collectAsStateWithLifecycle()

    val radioList = viewModel.radioList
    val favoriteRadios by viewModel.favoriteRadios.collectAsStateWithLifecycle()
    val currentRadio by viewModel.currentRadio.collectAsStateWithLifecycle()
    val isPlayingRadio by viewModel.isPlayingRadio.collectAsStateWithLifecycle()
    val radioVolume by viewModel.radioVolume.collectAsStateWithLifecycle()

    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isGeneratingAi by viewModel.isGeneratingAi.collectAsStateWithLifecycle()
    val aiInputText by viewModel.aiInputText.collectAsStateWithLifecycle()

    val navItems = listOf(
        NavItem("Dépêches", Icons.Default.Newspaper, "nav_actu"),
        NavItem("Météo", Icons.Default.WbSunny, "nav_weather"),
        NavItem("Radios", Icons.Default.Radio, "nav_radio"),
        NavItem("Gnanhi AI", Icons.Default.AutoAwesome, "nav_ai"),
        NavItem("Culture", Icons.Default.Celebration, "nav_culture"),
        NavItem("Favoris", Icons.Default.Bookmark, "nav_saved", badgeCount = savedArticles.size + favoriteRadios.size)
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppHeader(
                timeGmt = timeGmt,
                dateGmt = dateGmt
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                navItems.forEachIndexed { index, item ->
                    val isSelected = selectedTab == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.selectTab(index) },
                        icon = {
                            if (item.badgeCount > 0) {
                                BadgedBox(badge = { Badge { Text("${item.badgeCount}") } }) {
                                    Icon(item.icon, contentDescription = item.title)
                                }
                            } else {
                                Icon(item.icon, contentDescription = item.title)
                            }
                        },
                        label = {
                            Text(
                                text = item.title,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = IvoirienOrange,
                            selectedTextColor = IvoirienOrange,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                        ),
                        modifier = Modifier.testTag(item.tag)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                0 -> NewsScreen(
                    articles = articles,
                    savedArticles = savedArticles,
                    selectedCategory = selectedCategory,
                    selectedArticle = selectedArticle,
                    onSelectCategory = viewModel::selectCategory,
                    onOpenArticle = viewModel::openArticle,
                    onCloseArticle = viewModel::closeArticle,
                    onToggleSave = viewModel::toggleSaveArticle,
                    onAskAiSummary = { prompt ->
                        viewModel.selectTab(3) // Switch to AI Tab
                        viewModel.sendAiPrompt(prompt)
                    }
                )

                1 -> WeatherClockScreen(
                    timeGmt = timeGmt,
                    dateGmt = dateGmt,
                    weatherList = weatherList,
                    currencyRates = currencyRates,
                    converterAmount = converterAmount,
                    selectedCurrencyCode = selectedCurrencyCode,
                    calculatedXof = viewModel.getCalculatedXof(),
                    onSetAmount = viewModel::setConverterAmount,
                    onSetCurrency = viewModel::setSelectedCurrencyCode
                )

                2 -> RadioScreen(
                    radioList = radioList,
                    favoriteRadios = favoriteRadios,
                    currentRadio = currentRadio,
                    isPlaying = isPlayingRadio,
                    volume = radioVolume,
                    onSelectRadio = viewModel::selectRadio,
                    onTogglePlay = viewModel::togglePlayRadio,
                    onToggleFavorite = viewModel::toggleFavoriteRadio,
                    onVolumeChange = viewModel::setRadioVolume
                )

                3 -> GnanhiAiScreen(
                    chatMessages = chatMessages,
                    isGenerating = isGeneratingAi,
                    inputText = aiInputText,
                    onInputTextChange = viewModel::setAiInputText,
                    onSendPrompt = viewModel::sendAiPrompt,
                    onClearChat = viewModel::clearChat
                )

                4 -> CultureScreen(
                    culturalEvents = viewModel.culturalEvents,
                    recipes = viewModel.recipes
                )

                5 -> BookmarksScreen(
                    savedArticles = savedArticles,
                    favoriteRadios = favoriteRadios,
                    onOpenArticle = viewModel::openArticle,
                    onRemoveArticle = viewModel::removeArticle,
                    onSelectRadio = viewModel::selectRadio,
                    onRemoveRadio = viewModel::removeFavoriteRadio
                )
            }
        }
    }
}
