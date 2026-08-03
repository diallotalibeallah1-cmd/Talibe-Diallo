package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Côte d'Ivoire Inspired Brand Palette (Luminous, Professional, Education Modern)
val IvoirienGreen = Color(0xFF009E60)       // Couleur principale : Vert (#009E60)
val IvoirienGreenDark = Color(0xFF007A4B)
val IvoirienGreenLight = Color(0xFFE8F8F0)

val IvoirienOrange = Color(0xFFF77F00)      // Couleur secondaire : Orange (#F77F00)
val IvoirienOrangeDark = Color(0xFFD36A00)
val IvoirienOrangeLight = Color(0xFFFFF4E6)

val IvoirienGold = Color(0xFFFFB800)
val IvoirienCream = Color(0xFFFFFFFF)       // Couleur d'accent : Blanc (#FFFFFF)

// Crisp Luminous Light Mode Palette (Default)
val LightBackground = Color(0xFFF8FAF9)     // Lumineux et rassurant, jamais de fond noir par défaut
val LightSurface = Color(0xFFFFFFFF)        // Cartes blanches avec ombre légère
val LightSurfaceVariant = Color(0xFFF0F5F2)
val LightCardBorder = Color(0xFFE2E8F0)

// Text Colors
val TextPrimary = Color(0xFF333333)         // Couleur du texte : Gris foncé (#333333)
val TextSecondary = Color(0xFF64748B)
val TextMuted = Color(0xFF94A3B8)

// Luminous Light Mode Palette enforced across all surfaces
val DarkBackground = LightBackground
val DarkSurface = LightSurface
val DarkSurfaceVariant = LightSurfaceVariant
val DarkCardBorder = LightCardBorder
val TextPrimaryDark = TextPrimary
val TextSecondaryDark = TextSecondary

// Aliases for compatibility
val TextPrimaryLight = TextPrimary
val TextSecondaryLight = TextSecondary
val ButtonGreen = IvoirienGreen
val CardSurface = LightSurface
val CardBorder = LightCardBorder



