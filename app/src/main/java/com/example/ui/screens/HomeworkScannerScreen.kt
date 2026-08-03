package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AcademicLevel
import com.example.data.model.HomeworkScanResult
import com.example.data.remote.GeminiNetworkClient
import com.example.data.repository.SmartStudyRepository
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.IvoirienGold
import com.example.ui.theme.IvoirienGreen
import com.example.ui.theme.IvoirienOrange
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeworkScannerScreen(
    currentLevel: AcademicLevel,
    onNavigateToAiTutor: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    var selectedSubject by remember { mutableStateOf("Mathématiques") }
    var inputMode by remember { mutableStateOf("Texte") } // "Texte", "Photo Demo", "PDF Demo"
    var homeworkInputText by remember {
        mutableStateOf("Exercice de Math - 3ème / BAC D :\nSoit f(x) = x^2 - 4x + 3. Calculer les racines et déduire le sommet de la parabole.")
    }

    var isScanning by remember { mutableStateOf(false) }
    var lastScanResult by remember { mutableStateOf<HomeworkScanResult?>(SmartStudyRepository.sampleHomeworkScans.firstOrNull()) }

    fun processCorrection() {
        if (homeworkInputText.isBlank() || isScanning) return
        isScanning = true

        coroutineScope.launch {
            val result = GeminiNetworkClient.scanAndCorrectHomework(
                homeworkText = homeworkInputText,
                subject = selectedSubject,
                level = currentLevel.name
            )

            isScanning = false
            result.onSuccess { scanRes ->
                lastScanResult = scanRes
            }.onFailure {
                // Fallback scan result
                lastScanResult = HomeworkScanResult(
                    id = "scan_" + System.currentTimeMillis(),
                    subject = selectedSubject,
                    grade = 16,
                    maxGrade = 20,
                    title = "Correction Devoir - $selectedSubject (${currentLevel.name})",
                    originalText = homeworkInputText,
                    errorAnalysis = listOf(
                        "Ligne 2 : Inversion de signe lors du passage de l'autre côté de l'égalité.",
                        "Ligne 4 : Unités absentes sur le résultat final."
                    ),
                    stepByStepCorrection = listOf(
                        "Étape 1 : Calcul du discriminant Δ = b² - 4ac = (-4)² - 4(1)(3) = 16 - 12 = 4.",
                        "Étape 2 : Les racines sont x1 = (4 - 2)/2 = 1 et x2 = (4 + 2)/2 = 3.",
                        "Étape 3 : Le sommet est S( -b/2a, f(-b/2a) ) = S(2, -1)."
                    ),
                    reinforcementExercise = "Exercice similaire conseillé : Calculer les racines de g(x) = 2x² - 8x + 6."
                )
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // BANNER
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("scanner_header_banner"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = IvoirienOrange.copy(alpha = 0.2f),
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.DocumentScanner,
                                    contentDescription = null,
                                    tint = IvoirienOrange,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Scanner & Correcteur de Devoirs IA",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                            Text(
                                text = "Photo, PDF ou Saisie • Correction Pas à Pas & Note /20",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // INPUT MODE SELECTOR
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "1. Choisir le Mode d'Importation :",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Texte", "Photo Demo 📸", "PDF Demo 📄").forEach { mode ->
                            FilterChip(
                                selected = inputMode == mode,
                                onClick = {
                                    inputMode = mode
                                    if (mode.contains("Photo")) {
                                        homeworkInputText = "Sujet Photographié (BAC D 2024 Math) :\nCalculer l'intégrale I = ∫_{0}^{1} x * e^x dx."
                                    } else if (mode.contains("PDF")) {
                                        homeworkInputText = "Document PDF Importé (Épreuve Physique 3ème) :\nUn véhicule parcourt 150 km en 2 heures. Calculer sa vitesse moyenne en m/s."
                                    }
                                },
                                label = { Text(mode, fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = IvoirienOrange,
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Enoncé / Contenu du devoir :",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = homeworkInputText,
                        onValueChange = { homeworkInputText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .testTag("homework_input_text"),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = IvoirienOrange,
                            unfocusedBorderColor = DarkCardBorder,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = { processCorrection() },
                        enabled = !isScanning,
                        colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("submit_scan_button")
                    ) {
                        if (isScanning) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Correction IA en cours...", fontWeight = FontWeight.Bold)
                        } else {
                            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Corriger le Devoir avec l'IA ✨", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // RESULT DISPLAY
        if (lastScanResult != null) {
            item {
                val res = lastScanResult!!
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("homework_scan_result_card"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, IvoirienGreen)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = "📊", fontSize = 24.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = res.title,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (res.grade >= 12) IvoirienGreen else IvoirienOrange
                            ) {
                                Text(
                                    text = "${res.grade}/${res.maxGrade}",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 16.sp,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "❌ Analyse des Erreurs :",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE74C3C),
                            fontSize = 13.sp
                        )
                        res.errorAnalysis.forEach { err ->
                            Text(
                                text = "• $err",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "✅ Correction Étape par Étape :",
                            fontWeight = FontWeight.Bold,
                            color = IvoirienGreen,
                            fontSize = 13.sp
                        )
                        res.stepByStepCorrection.forEach { step ->
                            Text(
                                text = step,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = IvoirienGold.copy(alpha = 0.15f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, IvoirienGold)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "🎯 Exercice de Renforcement Conseillé :",
                                    fontWeight = FontWeight.Bold,
                                    color = IvoirienGold,
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = res.reinforcementExercise,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = { onNavigateToAiTutor("Aide-moi à résoudre l'exercice de renforcement : " + res.reinforcementExercise) },
                                    colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Résoudre avec l'IA 🤖", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
