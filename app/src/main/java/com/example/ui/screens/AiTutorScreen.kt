package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AcademicLevel
import com.example.data.remote.GeminiNetworkClient
import com.example.data.remote.GnanhiAiResult
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.IvoirienGreen
import com.example.ui.theme.IvoirienOrange
import kotlinx.coroutines.launch

data class ChatMessageItem(
    val sender: String, // "user" or "ai"
    val text: String,
    val timestamp: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiTutorScreen(
    currentLevel: AcademicLevel,
    initialPrompt: String = "",
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val clipboardManager = LocalClipboardManager.current

    var selectedMode by remember { mutableStateOf("Explication") }
    var selectedSubject by remember { mutableStateOf("Mathématiques") }
    var userPromptInput by remember { mutableStateOf(initialPrompt) }
    var isGenerating by remember { mutableStateOf(false) }

    val modes = listOf("Explication", "Pas à Pas", "Générer Exercice", "Astuces Mémorisation")
    val subjects = listOf("Mathématiques", "Physique-Chimie", "SVT", "Philosophie", "Français", "Histoire-Géo", "Anglais")

    val chatHistory = remember {
        mutableStateListOf(
            ChatMessageItem(
                sender = "ai",
                text = "Bonjour ! Je suis SmartStudy CI 🇨🇮, ton tuteur intelligent pour le niveau " + currentLevel.name + ".\n\nPose-moi tes questions sur le programme officiel du MENA, envoie un exercice à résoudre étape par étape ou demande-moi de générer un sujet d'entraînement !",
                timestamp = "Aujourd'hui"
            )
        )
    }

    LaunchedEffect(initialPrompt) {
        if (initialPrompt.isNotBlank()) {
            userPromptInput = initialPrompt
        }
    }

    fun sendMessage() {
        val prompt = userPromptInput.trim()
        if (prompt.isBlank() || isGenerating) return

        userPromptInput = ""
        chatHistory.add(ChatMessageItem(sender = "user", text = prompt, timestamp = "Maintenant"))
        isGenerating = true

        coroutineScope.launch {
            listState.animateScrollToItem(chatHistory.size - 1)
            val result = GeminiNetworkClient.askSmartStudyTutor(
                userPrompt = prompt,
                level = currentLevel.name,
                subject = selectedSubject,
                mode = selectedMode
            )

            isGenerating = false
            result.onSuccess { aiResult ->
                chatHistory.add(ChatMessageItem(sender = "ai", text = aiResult.text, timestamp = "Maintenant"))
            }.onFailure { err ->
                chatHistory.add(
                    ChatMessageItem(
                        sender = "ai",
                        text = "💡 [Mode Révision Hors Ligne] " + prompt + "\n\nVoici l'explication Pédagogique pour " + currentLevel.name + " (" + selectedSubject + ") :\n\n1. Repérez les données de l'énoncé.\n2. Appliquez la formule officielle du cours MENA.\n3. Rédigez clairement votre justification avec les unités.",
                        timestamp = "Maintenant"
                    )
                )
            }
            listState.animateScrollToItem(chatHistory.size - 1)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // TOP MODES & SUBJECTS BAR
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkSurface)
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = IvoirienOrange,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "SmartStudy Assistant IA • ${currentLevel.name}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // MODES CHIPS
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(modes) { m ->
                    FilterChip(
                        selected = selectedMode == m,
                        onClick = { selectedMode = m },
                        label = { Text(m, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = IvoirienOrange,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // SUBJECTS CHIPS
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(subjects) { sub ->
                    FilterChip(
                        selected = selectedSubject == sub,
                        onClick = { selectedSubject = sub },
                        label = { Text(sub, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = IvoirienGreen,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        // CHAT MESSAGES LIST
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(chatHistory) { msg ->
                val isUser = msg.sender == "user"
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                ) {
                    if (!isUser) {
                        Surface(
                            shape = CircleShape,
                            color = IvoirienOrange,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = "🇨🇮", fontSize = 16.sp)
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    Card(
                        modifier = Modifier
                            .widthIn(max = 280.dp)
                            .testTag(if (isUser) "user_chat_bubble" else "ai_chat_bubble"),
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isUser) 16.dp else 4.dp,
                            bottomEnd = if (isUser) 4.dp else 16.dp
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isUser) IvoirienOrange else DarkSurface
                        ),
                        border = if (!isUser) androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder) else null
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                                color = Color.White
                            )

                            if (!isUser) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    IconButton(
                                        onClick = { clipboardManager.setText(AnnotatedString(msg.text)) },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "Copier",
                                            tint = Color.LightGray,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (isGenerating) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = IvoirienOrange,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "SmartStudy IA réfléchit à la meilleure explication Pédagogique...",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // QUICK SUGGESTION PROMPTS
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val suggestions = listOf(
                "Explique le théorème de Thalès avec un exemple",
                "Génère un sujet de révision BAC sur les limites",
                "Donne 3 astuces pour réussir la dissertation philo",
                "Comment équilibrer une réaction chimique ?"
            )
            items(suggestions) { sugg ->
                SuggestionChip(
                    onClick = {
                        userPromptInput = sugg
                        sendMessage()
                    },
                    label = { Text(sugg, fontSize = 11.sp, color = Color.White) },
                    colors = SuggestionChipDefaults.suggestionChipColors(containerColor = DarkSurface)
                )
            }
        }

        // INPUT FIELD BAR
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = DarkSurface,
            tonalElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = userPromptInput,
                    onValueChange = { userPromptInput = it },
                    placeholder = { Text("Pose une question à ton tuteur...", fontSize = 13.sp, color = Color.Gray) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_input_field"),
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = IvoirienOrange,
                        unfocusedBorderColor = DarkCardBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = { sendMessage() },
                    modifier = Modifier
                        .size(44.dp)
                        .background(IvoirienOrange, CircleShape)
                        .testTag("ai_send_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Envoyer",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
