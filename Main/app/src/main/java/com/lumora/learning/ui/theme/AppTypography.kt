package com.lumora.learning.ui.theme

import androidx.compose.ui.text.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

// Dyslexia-friendly typography system
// Increased line height and letter spacing improve readability for dyslexic users

val DyslexiaFontFamily = FontFamily.Default

val DyslexiaDisplayLarge = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 32.sp,
    fontWeight = FontWeight.Normal,
    lineHeight = 40.sp,
    letterSpacing = 0.3.em
)

val DyslexiaDisplayMedium = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 28.sp,
    fontWeight = FontWeight.Normal,
    lineHeight = 36.sp,
    letterSpacing = 0.25.em
)

val DyslexiaHeadlineLarge = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 24.sp,
    fontWeight = FontWeight.SemiBold,
    lineHeight = 32.sp,
    letterSpacing = 0.2.em
)

val DyslexiaHeadlineMedium = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 20.sp,
    fontWeight = FontWeight.SemiBold,
    lineHeight = 28.sp,
    letterSpacing = 0.15.em
)

val DyslexiaHeadlineSmall = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 18.sp,
    fontWeight = FontWeight.SemiBold,
    lineHeight = 26.sp,
    letterSpacing = 0.15.em
)

val DyslexiaTitleLarge = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 18.sp,
    fontWeight = FontWeight.SemiBold,
    lineHeight = 24.sp,
    letterSpacing = 0.15.em
)

val DyslexiaTitleMedium = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 16.sp,
    fontWeight = FontWeight.SemiBold,
    lineHeight = 22.sp,
    letterSpacing = 0.1.em
)

val DyslexiaBodyLarge = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 16.sp,
    fontWeight = FontWeight.Normal,
    lineHeight = 24.sp,
    letterSpacing = 0.5.em
)

val DyslexiaBodyMedium = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 14.sp,
    fontWeight = FontWeight.Normal,
    lineHeight = 22.sp,
    letterSpacing = 0.25.em
)

val DyslexiaBodySmall = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 12.sp,
    fontWeight = FontWeight.Normal,
    lineHeight = 18.sp,
    letterSpacing = 0.1.em
)

val DyslexiaLabelLarge = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 14.sp,
    fontWeight = FontWeight.Medium,
    lineHeight = 20.sp,
    letterSpacing = 0.1.em
)

val DyslexiaCaption = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 12.sp,
    fontWeight = FontWeight.Normal,
    lineHeight = 16.sp,
    letterSpacing = 0.5.em
)

val DyslexiaCaptionSmall = androidx.compose.ui.text.TextStyle(
    fontFamily = DyslexiaFontFamily,
    fontSize = 10.sp,
    fontWeight = FontWeight.Normal,
    lineHeight = 14.sp,
    letterSpacing = 0.25.em
)