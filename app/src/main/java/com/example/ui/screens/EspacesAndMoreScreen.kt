package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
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
import com.example.data.model.SubscriptionPlan
import com.example.data.repository.SmartStudyRepository
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.IvoirienGold
import com.example.ui.theme.IvoirienGreen
import com.example.ui.theme.IvoirienOrange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EspacesAndMoreScreen(
    currentLevel: AcademicLevel,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableStateOf("Planning") } // "Planning", "Espace Parent", "Espace Enseignant", "Pass Premium"
    var selectedPaymentMethod by remember { mutableStateOf("Orange Money") }
    var showPaymentSuccessModal by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // TOP TAB CHIPS
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = DarkSurface,
            tonalElevation = 4.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("Planning", "Espace Parent", "Enseignant", "Pass Premium").forEach { tab ->
                    FilterChip(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        label = { Text(tab, fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = IvoirienOrange,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (activeTab == "Planning") {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "📅 Planning de Révision Intelligent",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                            Text(
                                text = "Calendrier généré selon tes examens et ton temps libre",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                items(SmartStudyRepository.samplePlannerEvents) { event ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (event.isCompleted) IvoirienGreen else DarkCardBorder
                        )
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
                                    Text(
                                        text = event.subject,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = Color.White
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = IvoirienOrange.copy(alpha = 0.2f)
                                    ) {
                                        Text(
                                            text = event.date + " • " + event.timeSlot,
                                            fontSize = 10.sp,
                                            color = IvoirienOrange,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = event.topic,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Checkbox(
                                checked = event.isCompleted,
                                onCheckedChange = { /* toggle */ },
                                colors = CheckboxDefaults.colors(checkedColor = IvoirienGreen)
                            )
                        }
                    }
                }
            } else if (activeTab == "Espace Parent") {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "👨‍👩‍👧‍👦 Espace Suivi Parent",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                            Text(
                                text = "Consultez la progression, les temps de révision et le bulletin estimé de votre enfant",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text("Élève suivi", fontSize = 10.sp, color = Color.Gray)
                                    Text("Talibe Diallo", fontWeight = FontWeight.Bold, color = Color.White)
                                }
                                Column {
                                    Text("Classe", fontSize = 10.sp, color = Color.Gray)
                                    Text(currentLevel.name, fontWeight = FontWeight.Bold, color = IvoirienOrange)
                                }
                                Column {
                                    Text("Moyenne Estimée", fontSize = 10.sp, color = Color.Gray)
                                    Text("15.8 / 20", fontWeight = FontWeight.Bold, color = IvoirienGreen)
                                }
                            }
                        }
                    }
                }
            } else if (activeTab == "Enseignant") {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DarkCardBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "👨‍🏫 Espace Enseignant / Professeur",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                            Text(
                                text = "Déposer des fiches de cours, créer des devoirs et suivre les statistiques de classe",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = { /* Deposer */ },
                                colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(imageVector = Icons.Default.UploadFile, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Déposer un Cours ou Devoir PDF", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            } else {
                // PASS PREMIUM / MOBILE MONEY
                items(SmartStudyRepository.subscriptionPlans) { plan ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (plan.isPopular) IvoirienOrange else DarkCardBorder
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = plan.title,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                                Text(
                                    text = plan.priceFcfa,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 18.sp,
                                    color = IvoirienOrange
                                )
                            }

                            Text(
                                text = plan.duration + " • " + plan.description,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            plan.features.forEach { feat ->
                                Text(
                                    text = "✓ $feat",
                                    fontSize = 11.sp,
                                    color = Color.White,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(text = "Payer par Mobile Money 🇨🇮 :", fontSize = 11.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf("Orange Money", "MTN MoMo", "Wave", "Carte Visa").forEach { pm ->
                                    FilterChip(
                                        selected = selectedPaymentMethod == pm,
                                        onClick = { selectedPaymentMethod = pm },
                                        label = { Text(pm, fontSize = 10.sp) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = IvoirienGreen,
                                            selectedLabelColor = Color.White
                                        ),
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Button(
                                onClick = { showPaymentSuccessModal = true },
                                colors = ButtonDefaults.buttonColors(containerColor = IvoirienOrange),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Souscrire via $selectedPaymentMethod", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showPaymentSuccessModal) {
        AlertDialog(
            onDismissRequest = { showPaymentSuccessModal = false },
            confirmButton = {
                Button(
                    onClick = { showPaymentSuccessModal = false },
                    colors = ButtonDefaults.buttonColors(containerColor = IvoirienGreen)
                ) {
                    Text("Super, merci ! 🎓")
                }
            },
            title = { Text("Paiement $selectedPaymentMethod Confirmé ! 🇨🇮") },
            text = { Text("Félicitations ! Votre Pass SmartStudy CI est activé. Vous bénéficiez de toutes les fonctionnalités illimitées pour réussir vos examens.") },
            containerColor = DarkSurface
        )
    }
}
