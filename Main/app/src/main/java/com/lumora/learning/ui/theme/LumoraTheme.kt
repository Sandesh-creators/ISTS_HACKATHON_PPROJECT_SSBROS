package com.lumora.learning.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.lumora.learning.ui.theme.AccessibilityPreferences.Companion.getInstance

// Theme state - persists via DataStore
var isDarkMode by mutableStateOf(false)
    private set

var fontSizeMultiplier by mutableStateOf(1f)
    private set

var lineHeightMultiplier by mutableStateOf(1f)
    private set

var letterSpacingMultiplier by mutableStateOf(1f)
    private set

var textToSpeechEnabled by mutableStateOf(false)
    private set

var highContrast by mutableStateOf(false)
    private set

var reducedMotion by mutableStateOf(false)
    private set

// Initialize from DataStore
fun initializeAccessibility(context: android.content.Context) {
    val prefs = com.lumora.learning.core.accessibility.AccessibilityManager.get()
    isDarkMode = prefs.preferences.themeMode == "dark"
    fontSizeMultiplier = prefs.preferences.fontSize / 16f
    lineHeightMultiplier = prefs.preferences.lineSpacing / 1.5f
    letterSpacingMultiplier = prefs.preferences.letterSpacing / 0.5f
    textToSpeechEnabled = prefs.preferences.textToSpeechEnabled
    highContrast = prefs.preferences.highContrast
    reducedMotion = prefs.preferences.reducedMotion
}

// Material 3 Theme wrapper
@Composable
fun LumoraTheme(
    darkMode: Boolean = isSystemInDarkMode(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkMode) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

// Helper to get dyslexia typography with current scaling
fun dyslexiaTextStyle(
    baseStyle: androidx.compose.ui.text.TextStyle,
    fontSizeMultiplier: Float = 1f,
    lineHeightMultiplier: Float = 1f,
    letterSpacingMultiplier: Float = 1f
): androidx.compose.ui.text.TextStyle {
    return baseStyle.copy(
        fontSize = baseStyle.fontSize?.let { it * fontSizeMultiplier },
        lineHeight = baseStyle.lineHeight?.let { it * lineHeightMultiplier },
        letterSpacing = if (baseStyle.letterSpacing != null) baseStyle.letterSpacing * letterSpacingMultiplier else null
    )
}

// Accessible color helpers
fun subjectAccentColor(subjectId: String): Color {
    return when (subjectId) {
        "mathematics" -> Color(0xFF3B82F6)
        "physics" -> Color(0xFF8B5CF6)
        "chemistry" -> Color(0xFFEF4444)
        "biology" -> Color(0xFF10B981)
        else -> Color(0xFF3B82F6)
    }
}

// Convenience composable for dyslexia-styled text
@Composable
fun DyslexiaText(
    text: String,
    style: androidx.compose.ui.text.TextStyle = DyslexiaBodyMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    modifier: Modifier = Modifier,
    maxLines: Int = Int.MAX_VALUE,
    fontSizeMultiplier: Float = fontSizeMultiplier,
    lineHeightMultiplier: Float = lineHeightMultiplier,
    letterSpacingMultiplier: Float = letterSpacingMultiplier
) {
    androidx.compose.material3.Text(
        text = text,
        style = dyslexiaTextStyle(style, fontSizeMultiplier, lineHeightMultiplier, letterSpacingMultiplier),
        color = color,
        modifier = modifier,
        maxLines = maxLines,
        softWrap = true
    )
}

// Section header component
@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        DyslexiaText(
            text = title,
            style = DyslexiaHeadingLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontSizeMultiplier = fontSizeMultiplier,
            lineHeightMultiplier = lineHeightMultiplier,
            letterSpacingMultiplier = letterSpacingMultiplier
        )
        if (subtitle != null) {
            DyslexiaText(
                text = subtitle,
                style = DyslexiaBodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSizeMultiplier = fontSizeMultiplier,
                lineHeightMultiplier = lineHeightMultiplier,
                letterSpacingMultiplier = letterSpacingMultiplier
            )
        }
    }
}