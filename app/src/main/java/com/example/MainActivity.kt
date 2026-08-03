package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Map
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.SearchResultType
import com.example.ui.components.AuthBottomSheet
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Widgets
import com.example.ui.components.GlobalSearchSheet
import com.example.ui.components.TopAppHeader
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.EspacesAndMoreScreen
import com.example.ui.screens.ExamsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.HomeworkScannerScreen
import com.example.ui.screens.QuizzesScreen
import com.example.ui.theme.IvoirienOrange
import com.example.ui.theme.SmartStudyTheme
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
            SmartStudyTheme {
                SmartStudyApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun SmartStudyApp(viewModel: MainViewModel) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedAcademicLevel by viewModel.selectedAcademicLevel.collectAsStateWithLifecycle()
    val userStudyProfile by viewModel.userStudyProfile.collectAsStateWithLifecycle()
    val initialAiPrompt by viewModel.initialAiPrompt.collectAsStateWithLifecycle()

    val isLoggedIn by viewModel.isLoggedIn.collectAsStateWithLifecycle()
    val currentUserEmail by viewModel.currentUserEmail.collectAsStateWithLifecycle()
    val currentUserName by viewModel.currentUserName.collectAsStateWithLifecycle()
    val userAvatarEmoji by viewModel.userAvatarEmoji.collectAsStateWithLifecycle()
    val authProvider by viewModel.authProvider.collectAsStateWithLifecycle()
    val showAuthSheet by viewModel.showAuthSheet.collectAsStateWithLifecycle()
    val isOfflineMode by viewModel.isOfflineMode.collectAsStateWithLifecycle()
    val globalSearchQuery by viewModel.globalSearchQuery.collectAsStateWithLifecycle()
    val isGlobalSearchActive by viewModel.isGlobalSearchActive.collectAsStateWithLifecycle()
    val globalSearchResults by viewModel.globalSearchResults.collectAsStateWithLifecycle()

    val navItems = listOf(
        NavItem("Révision", Icons.Default.School, "nav_home"),
        NavItem("Annales", Icons.Default.Assignment, "nav_exams"),
        NavItem("Tuteur IA", Icons.Default.AutoAwesome, "nav_ai"),
        NavItem("Scanner", Icons.Default.DocumentScanner, "nav_scanner"),
        NavItem("Quiz", Icons.Default.Quiz, "nav_quizzes"),
        NavItem("Espaces", Icons.Default.Widgets, "nav_espaces")
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppHeader(
                isLoggedIn = isLoggedIn,
                userName = currentUserName,
                userAvatar = userAvatarEmoji,
                isOfflineMode = isOfflineMode,
                onOpenSearch = { viewModel.setGlobalSearchActive(true) },
                onOpenAuth = { viewModel.setShowAuthSheet(true) },
                onToggleOfflineMode = { viewModel.toggleOfflineMode() }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF1B1B1B),
                contentColor = Color.White,
                tonalElevation = 10.dp
            ) {
                navItems.forEachIndexed { index, item ->
                    val isSelected = selectedTab == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.selectTab(index) },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                modifier = Modifier.size(22.dp)
                            )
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
                            indicatorColor = IvoirienOrange.copy(alpha = 0.22f),
                            unselectedIconColor = Color(0xFFB0B0B0),
                            unselectedTextColor = Color(0xFFB0B0B0)
                        ),
                        modifier = Modifier.testTag(item.tag)
                    )
                }
            }
        }
    ) { innerPadding ->
        AnimatedContent(
            targetState = selectedTab,
            transitionSpec = {
                fadeIn(animationSpec = tween(280)) togetherWith fadeOut(animationSpec = tween(200))
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            label = "tab_transition"
        ) { targetTab ->
            when (targetTab) {
                0 -> HomeScreen(
                    selectedLevel = selectedAcademicLevel,
                    onSelectLevel = viewModel::setSelectedAcademicLevel,
                    onNavigateToAiTutor = { prompt -> viewModel.navigateToAiWithPrompt(prompt) },
                    onNavigateToExam = { viewModel.selectTab(1) },
                    onNavigateToScanner = { viewModel.selectTab(3) },
                    onNavigateToQuizzes = { viewModel.selectTab(4) },
                    onNavigateToPlanning = { viewModel.selectTab(5) },
                    userProfile = userStudyProfile
                )

                1 -> ExamsScreen(
                    onAskAiAboutPaper = { prompt -> viewModel.navigateToAiWithPrompt(prompt) }
                )

                2 -> AiTutorScreen(
                    currentLevel = selectedAcademicLevel,
                    initialPrompt = initialAiPrompt
                )

                3 -> HomeworkScannerScreen(
                    currentLevel = selectedAcademicLevel,
                    onNavigateToAiTutor = { prompt -> viewModel.navigateToAiWithPrompt(prompt) }
                )

                4 -> QuizzesScreen(
                    currentLevel = selectedAcademicLevel
                )

                5 -> EspacesAndMoreScreen(
                    currentLevel = selectedAcademicLevel
                )
            }
        }
    }

    if (showAuthSheet) {
        AuthBottomSheet(
            isLoggedIn = isLoggedIn,
            userName = currentUserName,
            userEmail = currentUserEmail,
            userAvatar = userAvatarEmoji,
            authProvider = authProvider,
            onDismiss = { viewModel.setShowAuthSheet(false) },
            onGoogleLogin = { viewModel.loginWithGoogle() },
            onEmailLogin = { email, name -> viewModel.loginWithEmail(email, name) },
            onLogout = { viewModel.logout() }
        )
    }

    if (isGlobalSearchActive) {
        GlobalSearchSheet(
            searchQuery = globalSearchQuery,
            searchResults = globalSearchResults,
            onQueryChange = { query -> viewModel.performGlobalSearch(query) },
            onCloseSearch = { viewModel.setGlobalSearchActive(false) },
            onResultSelected = { item ->
                viewModel.setGlobalSearchActive(false)
                when (item.type) {
                    com.example.data.model.SearchResultType.QUIZ -> viewModel.selectTab(4)
                    else -> viewModel.selectTab(0)
                }
            }
        )
    }
}
