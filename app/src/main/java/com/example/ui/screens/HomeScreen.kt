package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.data.repository.SmartStudyRepository
import com.example.ui.theme.CardBorder
import com.example.ui.theme.CardSurface
import com.example.ui.theme.IvoirienGold
import com.example.ui.theme.IvoirienGreen
import com.example.ui.theme.IvoirienGreenLight
import com.example.ui.theme.IvoirienOrange
import com.example.ui.theme.IvoirienOrangeLight
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    selectedLevel: AcademicLevel,
    onSelectLevel: (AcademicLevel) -> Unit,
    onNavigateToAiTutor: (String) -> Unit,
    onNavigateToExam: () -> Unit,
    onNavigateToScanner: () -> Unit,
    onNavigateToQuizzes: () -> Unit,
    onNavigateToPlanning: () -> Unit,
    userProfile: UserStudyProfile,
    modifier: Modifier = Modifier
) {
    var showLevelBottomSheet by remember { mutableStateOf(false) }
    var selectedSubjectFilter by remember { mutableStateOf<SubjectItem?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // TOP BANNER: SmartStudy CI Hero Header (Logo, Title, Slogan, Academic Level & Stats)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .testTag("home_level_banner"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    IvoirienGreen.copy(alpha = 0.08f),
                                    Color.Transparent
                                )
                            )
                        )
                        .padding(18.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        // BRAND HEADER: Logo moderne, SmartStudy CI, et Slogan
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            SmartStudyCiLogoBadge()
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "SmartStudy CI",
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 22.sp
                                        ),
                                        color = IvoirienGreen
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = IvoirienOrange.copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = "🇨🇮 CI",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = IvoirienOrange,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "Réussissons ensemble les examens en Côte d'Ivoire.",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 12.sp
                                    ),
                                    color = TextPrimary
                                )
                            }
                        }

                        // LEVEL SELECTION & EXAM COUNTDOWN STRIP
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = IvoirienOrange.copy(alpha = 0.12f),
                                modifier = Modifier.clickable { showLevelBottomSheet = true },
                                border = androidx.compose.foundation.BorderStroke(1.dp, IvoirienOrange.copy(alpha = 0.3f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.School,
                                        contentDescription = null,
                                        tint = IvoirienOrange,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = selectedLevel.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = IvoirienOrange
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.Default.ArrowDropDown,
                                        contentDescription = null,
                                        tint = IvoirienOrange,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = IvoirienGreen.copy(alpha = 0.12f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, IvoirienGreen.copy(alpha = 0.3f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Timer,
                                        contentDescription = null,
                                        tint = IvoirienGreen,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "J-42 avant " + (selectedLevel.examName ?: "Évaluations"),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = IvoirienGreen
                                    )
                                }
                            }
                        }

                        // USER WELCOME
                        Column {
                            Text(
                                text = "Bonjour " + userProfile.name + " 👋",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary
                            )
                            Text(
                                text = "Aujourd'hui : " + userProfile.level + " • " + userProfile.schoolName,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }

                        // STATS STRIP
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            StatBox(
                                icon = "🔥",
                                value = "${userProfile.streakDays} Jours",
                                label = "Série d'étude",
                                color = IvoirienOrange
                            )
                            StatBox(
                                icon = "⚡",
                                value = "${userProfile.xpPoints} XP",
                                label = userProfile.levelRank,
                                color = IvoirienGold
                            )
                            StatBox(
                                icon = "⏱️",
                                value = "${userProfile.totalStudyHours}h",
                                label = "Temps révision",
                                color = IvoirienGreen
                            )
                            StatBox(
                                icon = "📊",
                                value = "${userProfile.averageGrade}/20",
                                label = "Moyenne M3",
                                color = Color(0xFF8E44AD)
                            )
                        }
                    }
                }
            }
        }

        // QUICK ACTION TILES GRID
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "🚀 Actions Rapides de Révision",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickTile(
                        title = "Scanner Devoir",
                        subtitle = "Correction IA /20",
                        emoji = "📸",
                        gradient = listOf(Color(0xFFE67E22), Color(0xFFD35400)),
                        onClick = onNavigateToScanner,
                        modifier = Modifier.weight(1f)
                    )
                    QuickTile(
                        title = "Tuteur IA",
                        subtitle = "Pose tes questions",
                        emoji = "🤖",
                        gradient = listOf(Color(0xFF3498DB), Color(0xFF2980B9)),
                        onClick = { onNavigateToAiTutor("Explication") },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickTile(
                        title = "Annales " + (selectedLevel.examName ?: "Examens"),
                        subtitle = "Sujets & Corrigés",
                        emoji = "📜",
                        gradient = listOf(Color(0xFF2ECC71), Color(0xFF27AE60)),
                        onClick = onNavigateToExam,
                        modifier = Modifier.weight(1f)
                    )
                    QuickTile(
                        title = "Quiz & Cards",
                        subtitle = "Test chrono XP",
                        emoji = "🧩",
                        gradient = listOf(Color(0xFF9B59B6), Color(0xFF8E44AD)),
                        onClick = onNavigateToQuizzes,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // SUBJECTS HORIZONTAL FILTER & CARDS
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📚 Programme & Matières Officiel",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    TextButton(onClick = onNavigateToPlanning) {
                        Text("Mon Planning 📅", color = IvoirienOrange, fontSize = 12.sp)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedSubjectFilter == null,
                            onClick = { selectedSubjectFilter = null },
                            label = { Text("Toutes (" + SmartStudyRepository.subjects.size + ")") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = IvoirienOrange,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                    items(SmartStudyRepository.subjects) { sub ->
                        FilterChip(
                            selected = selectedSubjectFilter?.id == sub.id,
                            onClick = { selectedSubjectFilter = sub },
                            label = { Text("${sub.iconEmoji} ${sub.name}") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = IvoirienGreen,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }
        }

        // SUBJECT CARDS LIST
        items(
            if (selectedSubjectFilter != null) listOf(selectedSubjectFilter!!) else SmartStudyRepository.subjects
        ) { subject ->
            SubjectProgressCard(
                subject = subject,
                onStudyClick = { onNavigateToAiTutor(subject.name) },
                onQuizClick = onNavigateToQuizzes
            )
        }

        // RECOMMENDED LESSON / FLASHCARDS SECTION
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "💡 Leçon Recommandée de la Semaine",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(10.dp))

                val sampleModule = SmartStudyRepository.sampleCourses.first()
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = IvoirienOrange.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = sampleModule.subject + " • " + sampleModule.level,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = IvoirienOrange,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.BookmarkBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = sampleModule.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = sampleModule.summary,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { onNavigateToAiTutor(sampleModule.title) },
                                colors = ButtonDefaults.buttonColors(containerColor = IvoirienGreen),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Expliquer par l'IA", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }

                            OutlinedButton(
                                onClick = onNavigateToQuizzes,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Quiz Flash ⚡", fontSize = 12.sp, color = IvoirienGreen)
                            }
                        }
                    }
                }
            }
        }
    }

    // LEVEL SELECTION BOTTOM SHEET
    if (showLevelBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showLevelBottomSheet = false },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "🇨🇮 Choisir ton Niveau Scolaire",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary
                )
                Text(
                    text = "Sélectionne ta classe pour adapter les cours et annales du MENA",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    modifier = Modifier.heightIn(max = 400.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SmartStudyRepository.academicLevels) { level ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectLevel(level)
                                    showLevelBottomSheet = false
                                },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (level.id == selectedLevel.id) IvoirienOrange.copy(alpha = 0.25f) else MaterialTheme.colorScheme.surfaceVariant
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (level.id == selectedLevel.id) IvoirienOrange else Color.Transparent
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = level.name,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 15.sp
                                        )
                                        if (level.examName != null) {
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = IvoirienGreen
                                            ) {
                                                Text(
                                                    text = level.examName,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color.White,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        text = level.category + " • " + level.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                if (level.id == selectedLevel.id) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = IvoirienOrange
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatBox(icon: String, value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = icon, fontSize = 16.sp)
        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = color
        )
        Text(
            text = label,
            fontSize = 9.sp,
            color = TextSecondary
        )
    }
}

@Composable
fun SmartStudyCiLogoBadge(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.size(54.dp),
        shape = RoundedCornerShape(16.dp),
        color = IvoirienGreen.copy(alpha = 0.12f),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, IvoirienGreen.copy(alpha = 0.4f)),
        shadowElevation = 2.dp
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                ) {
                    Box(modifier = Modifier.weight(1f).fillMaxHeight().background(IvoirienOrange))
                    Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color.White))
                    Box(modifier = Modifier.weight(1f).fillMaxHeight().background(IvoirienGreen))
                }
                Spacer(modifier = Modifier.weight(1f))
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = "Livre",
                    tint = IvoirienGreen,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Ampoule",
                    tint = IvoirienOrange,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun QuickTile(
    title: String,
    subtitle: String,
    emoji: String,
    gradient: List<Color>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            gradient[0].copy(alpha = 0.12f),
                            Color.Transparent
                        )
                    )
                )
                .padding(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = emoji, fontSize = 28.sp)
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = TextPrimary
                    )
                    Text(
                        text = subtitle,
                        fontSize = 10.sp,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun SubjectProgressCard(
    subject: SubjectItem,
    onStudyClick: () -> Unit,
    onQuizClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = IvoirienOrange.copy(alpha = 0.15f),
                    modifier = Modifier.size(42.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = subject.iconEmoji, fontSize = 20.sp)
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = subject.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = IvoirienGreen.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "Coeff. ${subject.coefficient}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = IvoirienGreen,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = "${subject.modulesCount} modules • ${subject.description}",
                        fontSize = 11.sp,
                        color = TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            IconButton(onClick = onStudyClick) {
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = IvoirienGreen
                )
            }
        }
    }
}
