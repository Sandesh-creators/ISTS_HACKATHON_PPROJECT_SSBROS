package com.lumora.learning.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

// Accessible color palette - designed for dyslexia-friendly interfaces
// Soft backgrounds reduce visual stress, subject-specific colors provide visual identity

private val LightPrimary = Color(0xFF3B82F6)   // Calming blue
private val LightPrimaryContainer = Color(0xFFE0F2FE)
private val LightSecondary = Color(0xFF10B981)  // Gentle green
private val LightSurface = Color(0xFFFAF9F6)   // Off-white background (reduces glare)
private val LightSurfaceVariant = Color(0xFFF1F3F5)
private val LightOnPrimary = Color(0xFFFFFFFF)
private val LightOnSurface = Color(0xFF1C1C1E)
private val LightOnSurfaceVariant = Color(0xFF4B5563)
private val LightOutline = Color(0xFFE5E7EB)

private val DarkPrimary = Color(0xFF60A5FA)
private val DarkPrimaryContainer = Color(0xFF1E3A8A)
private val DarkSecondary = Color(0xFF34D399)
private val DarkSurface = Color(0xFF0F172A)   // Deep dark background
private val DarkSurfaceVariant = Color(0xFF1E293B)
private val DarkOnPrimary = Color(0xFF0F172A)
private val DarkOnSurface = Color(0xFFF8FAFC)
private val DarkOnSurfaceVariant = Color(0xFF94A3B8)
private val DarkOutline = Color(0xFF334155)

val SubjectColors = mapOf(
    "mathematics" to Color(0xFF3B82F6),
    "physics" to Color(0xFF8B5CF6),
    "chemistry" to Color(0xFFEF4444),
    "biology" to Color(0xFF10B981),
)

fun subjectColor(subjectId: String): Color {
    return SubjectColors[subjectId] ?: LightPrimary
}

val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = Color(0xFFFFFFFF),
    surface = LightSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurface = LightOnSurface,
    onSurfaceVariant = LightOnSurfaceVariant,
    background = LightSurface,
    onBackground = LightOnSurface,
    error = Color(0xFFEF4444),
    onError = Color(0xFFFFFFFF),
    outline = LightOutline,
    inverseSurface = Color(0xFF313131),
    inverseOnSurface = LightSurface,
    inversePrimary = LightPrimary,
)

val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = Color(0xFF0F172A),
    surface = DarkSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurface = DarkOnSurface,
    onSurfaceVariant = DarkOnSurfaceVariant,
    background = DarkSurface,
    onBackground = DarkOnSurface,
    error = Color(0xFFEF4444),
    onError = Color(0xFFFFFFFF),
    outline = DarkOutline,
    inverseSurface = DarkSurface,
    inverseOnSurface = Color(0xFF0F172A),
    inversePrimary = DarkPrimary,
)