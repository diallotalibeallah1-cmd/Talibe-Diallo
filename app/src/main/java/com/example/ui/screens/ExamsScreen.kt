package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ExamPaper
import com.example.data.repository.SmartStudyRepository
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.IvoirienGold
import com.example.ui.theme.IvoirienGreen
import com.example.ui.theme.IvoirienOrange
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamsScreen(
    onAskAiAboutPaper: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategoryFilter by remember { mutableStateOf("Tous") }
    var selectedYearFilter by remember { mutableStateOf<Int?>(null) }
    var activePaperDetail by remember { mutableStateOf<ExamPaper?>(null) }

    val categories = listOf("Tous", "BAC D", "BAC A", "BAC C", "BEPC", "CEPE", "Concours")
    val years = listOf(2024, 2023, 2022, 2021, 2020)

    val filteredPapers = remember(selectedCategoryFilter, selectedYearFilter) {
        SmartStudyRepository.pastExamPapers.filter { paper ->
            val matchCat = if (selectedCategoryFilter == "Tous") true else paper.examType == selectedCategoryFilter
            val matchYear = if (selectedYearFilter == null) true else paper.year == selectedYearFilter
            matchCat && matchYear
        }
    }

    if (activePaperDetail != null) {
        ExamPaperDetailViewer(
            paper = activePaperDetail!!,
            onClose = { activePaperDetail = null },
            onAskAi = { questionText ->
                onAskAiAboutPaper("Explique la correction du sujet " + activePaperDetail!!.title + " : " + questionText)
            }
        )
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // HEADER BANNER
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("exams_header_banner"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "📜", fontSize = 28.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Annales & Épreuves Officiel",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "CEPE, BEPC, BAC A/C/D/G/F & Concours - Ministère Éducation CI",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // EXAM TYPE FILTER CHIPS
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(categories) { cat ->
                            FilterChip(
                                selected = selectedCategoryFilter == cat,
                                onClick = { selectedCategoryFilter = cat },
                                label = { Text(cat, fontWeight = FontWeight.Bold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = IvoirienOrange,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // YEARS FILTER ROW
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = selectedYearFilter == null,
                                onClick = { selectedYearFilter = null },
                                label = { Text("Toutes Années") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = IvoirienGreen,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                        items(years) { year ->
                            FilterChip(
                                selected = selectedYearFilter == year,
                                onClick = { selectedYearFilter = year },
                                label = { Text("$year") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = IvoirienGreen,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            // EXAM PAPERS LIST
            items(filteredPapers) { paper ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clickable { activePaperDetail = paper },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = IvoirienOrange.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = paper.examType + " • " + paper.year,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = IvoirienOrange,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Schedule,
                                    contentDescription = null,
                                    tint = IvoirienGreen,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${paper.durationMinutes} min",
                                    fontSize = 11.sp,
                                    color = IvoirienGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = paper.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Matière : ${paper.subject} • Coeff : ${paper.coefficient} • Difficulté : ${paper.difficulty}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${paper.questions.size} Questions & Corrigé Officiel Step-by-Step",
                                fontSize = 11.sp,
                                color = Color.LightGray
                            )
                            Button(
                                onClick = { activePaperDetail = paper },
                                colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Ouvrir l'Épreuve", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExamPaperDetailViewer(
    paper: ExamPaper,
    onClose: () -> Unit,
    onAskAi: (String) -> Unit
) {
    var isTimerRunning by remember { mutableStateOf(false) }
    var secondsRemaining by remember { mutableStateOf(paper.durationMinutes * 60) }
    var activeTab by remember { mutableStateOf("Sujet") }

    LaunchedEffect(isTimerRunning, secondsRemaining) {
        if (isTimerRunning && secondsRemaining > 0) {
            delay(1000L)
            secondsRemaining -= 1
        }
    }

    val formattedTime = remember(secondsRemaining) {
        val hrs = secondsRemaining / 3600
        val mins = (secondsRemaining % 3600) / 60
        val secs = secondsRemaining % 60
        String.format("%02d:%02d:%02d", hrs, mins, secs)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Retour", tint = IvoirienOrange)
                }
                Text(
                    text = paper.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                IconButton(onClick = { onAskAi(paper.questions.firstOrNull() ?: "") }) {
                    Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = "Demander IA", tint = IvoirienGreen)
                }
            }
        }

        // TIMER CARD
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Chronomètre Simulation Épreuve", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            text = formattedTime,
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                            color = if (isTimerRunning) IvoirienOrange else MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Button(
                        onClick = { isTimerRunning = !isTimerRunning },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isTimerRunning) Color.Red else IvoirienGreen
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(if (isTimerRunning) "Pause ⏸️" else "Démarrer ⏱️", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // TAB SWITCH: SUJET vs CORRIGÉ vs MÉTHODOLOGIE
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Sujet", "Corrigé Officiel", "Méthodologie").forEach { tab ->
                    FilterChip(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        label = { Text(tab, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = IvoirienOrange,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (activeTab == "Sujet") {
            items(paper.questions) { q ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(text = q, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(onClick = { onAskAi(q) }) {
                            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(14.dp), tint = IvoirienOrange)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Demander une explication IA", fontSize = 11.sp, color = IvoirienOrange)
                        }
                    }
                }
            }
        } else if (activeTab == "Corrigé Officiel") {
            items(paper.correctionSteps) { step ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, IvoirienGreen.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(text = step, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        } else {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "💡 Conseils du Correcteur MENA Côte d'Ivoire",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = IvoirienGold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = paper.methodologyTips,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}
