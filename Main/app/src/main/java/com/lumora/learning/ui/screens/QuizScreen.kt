package com.lumora.learning.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.size
import com.lumora.learning.ui.components.*
import com.lumora.learning.ui.theme.*
import androidx.navigation.NavHostController

@Composable
fun QuizScreen(lessonId: String, navController: NavHostController) {
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }
    var showFeedback by remember { mutableStateOf(false) }
    var selectedIndex by remember { mutableStateOf(-1) }

    val questions = listOf(
        "What is 7 + 5?" to listOf("10", "11", "12", "13") to 2,
        "What is 15 - 8?" to listOf("5", "6", "7", "8") to 1,
        "What is 6 × 4?" to listOf("20", "24", "28", "32") to 1,
        "What is 20 ÷ 5?" to listOf("3", "4", "5", "6") to 1
    )
    val explanations = listOf(
        "7 + 5 = 12. You can verify this by counting up 5 from 7: 8, 9, 10, 11, 12.",
        "15 - 8 = 7. If you have 15 items and remove 8, 7 items remain.",
        "6 × 4 = 24. This means adding 6 four times: 6 + 6 + 6 + 6 = 24.",
        "20 ÷ 5 = 4. Splitting 20 items into 5 equal groups gives 4 items per group."
    )

    val questionText = questions[currentQuestionIndex].first
    val options = questions[currentQuestionIndex].second
    val correctIdx = questions[currentQuestionIndex].third

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Top
    ) {
        ScrollableColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Progress
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DyslexiaText(
                    text = "Question ${currentQuestionIndex + 1} of ${questions.size}",
                    style = DyslexiaBodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f
                )
                Spacer(modifier = Modifier.width(8.dp))
                DyslexiaText(
                    text = "Score: $score",
                    style = DyslexiaBodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f,
                    fontWeight = FontWeight.SemiBold
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            if (currentQuestionIndex < questions.size) {
                // Question card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                        horizontalAlignment = Alignment.Start
                    ) {
                        DyslexiaText(
                            text = questionText,
                            style = DyslexiaHeadlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 3
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
                        options.forEachIndexed { index, option ->
                            QuizOptionCard(
                                text = option,
                                isSelected = answered && selectedIndex == index,
                                isCorrect = answered && index == correctIdx && showFeedback,
                                isIncorrect = answered && selectedIndex == index && index != correctIdx && !isCorrect,
                                onClick = {
                                    if (!answered) {
                                        answered = true
                                        isCorrect = selectedIndex == correctIdx
                                        showFeedback = true
                                        if (isCorrect) score += 10
                                        selectedIndex = index
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().height(48.dp)
                            )
                            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(8.dp))
                        }
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))
                        if (showFeedback) {
                            DyslexiaText(
                                text = if (isCorrect) "Correct! Great job!" else "Not quite. ${explanations[currentQuestionIndex]}",
                                style = DyslexiaBodyMedium,
                                color = if (isCorrect) Color(0xFF10B981) else Color(0xFFEF4444),
                                fontSizeMultiplier = 1f,
                                lineHeightMultiplier = 1f,
                                letterSpacingMultiplier = 1f,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

                PrimaryButton(
                    text = if (currentQuestionIndex + 1 >= questions.size) "See Results" else "Next Question",
                    onClick = {
                        currentQuestionIndex++
                        answered = false
                        isCorrect = false
                        showFeedback = false
                        selectedIndex = -1
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                )
            } else {
                // Results
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
                ) {
                    Text(
                        text = if (score >= questions.size * 5) "🎉" else "📚",
                        fontSize = 64f,
                        textAlign = androidx.compose.ui.text.TextAlign.Center
                    )
                    DyslexiaText(
                        text = "Quiz Complete!",
                        style = DyslexiaHeadlineLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = androidx.compose.ui.text.TextAlign.Center
                    )
                    DyslexiaText(
                        text = "Score: $score / ${questions.size * 10}",
                        style = DyslexiaHeadlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = androidx.compose.ui.text.TextAlign.Center
                    )
                    DyslexiaText(
                        text = if (score >= questions.size * 5) "Excellent work! You've mastered this topic." else "Good effort! Review the material and try again.",
                        style = DyslexiaBodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        textAlign = androidx.compose.ui.text.TextAlign.Center,
                        maxLines = 2
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
                    PrimaryButton(
                        text = "Retry",
                        onClick = {
                            currentQuestionIndex = 0
                            score = 0
                            answered = false
                            isCorrect = false
                            showFeedback = false
                            selectedIndex = -1
                        },
                        modifier = Modifier.size(120.dp, 48.dp)
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                    SecondaryButton(
                        text = "Done",
                        onClick = {
                            navController.navigate("subject/mathematics")
                        },
                        modifier = Modifier.size(120.dp, 48.dp)
                    )
                }
            }
        }
    }
}