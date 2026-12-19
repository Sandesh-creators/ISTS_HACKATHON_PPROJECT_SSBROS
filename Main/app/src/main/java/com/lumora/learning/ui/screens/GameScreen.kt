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
import com.lumora.learning.ui.components.*
import com.lumora.learning.ui.theme.*
import androidx.navigation.NavHostController

@Composable
fun GameScreen(gameType: String, navController: NavHostController) {
    val gameColor = when (gameType) {
        "physics_challenge" -> Color(0xFF8B5CF6)
        "chemistry_match" -> Color(0xFFEF4444)
        else -> Color(0xFF3B82F6)
    }

    var score by remember { mutableStateOf(0) }
    var isGameOver by remember { mutableStateOf(false) }
    var currentTarget by remember { mutableStateOf("7") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gameColor.copy(alpha = 0.05f)),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ScrollableColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Game header
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = gameColor.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, gameColor.copy(alpha = 0.3f)),
                elevation = 0.dp
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    DyslexiaText(
                        text = gameType.replace("_", " ").capitalize(),
                        style = DyslexiaHeadlineMedium,
                        color = gameColor,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = FontWeight.SemiBold
                    )
                    DyslexiaText(
                        text = "Test your skills with interactive challenges",
                        style = DyslexiaBodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        textAlign = androidx.compose.ui.text.TextAlign.Center
                    )
                }
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            if (isGameOver) {
                // Game over screen
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
                ) {
                    Text(
                        text = "🎉",
                        fontSize = 64f,
                        textAlign = androidx.compose.ui.text.TextAlign.Center
                    )
                    DyslexiaText(
                        text = "Game Complete!",
                        style = DyslexiaHeadlineLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = androidx.compose.ui.text.TextAlign.Center
                    )
                    DyslexiaText(
                        text = "Final Score: $score",
                        style = DyslexiaHeadlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = androidx.compose.ui.text.TextAlign.Center
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
                    PrimaryButton(
                        text = "Play Again",
                        onClick = {
                            score = 0
                            isGameOver = false
                        },
                        modifier = Modifier.size(200.dp, 48.dp)
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                    SecondaryButton(
                        text = "Done",
                        onClick = { navController.navigate("dashboard") },
                        modifier = Modifier.size(200.dp, 48.dp)
                    )
                }
            } else {
                // Active game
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
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        DyslexiaText(
                            text = "Equation Builder",
                            style = DyslexiaHeadlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f,
                            fontWeight = FontWeight.SemiBold
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
                        DyslexiaText(
                            text = "3 + ___ = 10",
                            style = DyslexiaHeadlineLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = androidx.compose.ui.text.TextAlign.Center
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
                        ) {
                            listOf("5", "6", "7", "8").forEach { answer ->
                                Button(
                                    onClick = {
                                        if (answer == "7") {
                                            score += 10
                                            currentTarget = (7 + (score / 10)).toString()
                                        }
                                    },
                                    modifier = Modifier.size(64.dp, 48.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.surface,
                                        contentColor = MaterialTheme.colorScheme.onSurface
                                    )
                                ) {
                                    DyslexiaText(
                                        text = answer,
                                        style = DyslexiaBodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontSizeMultiplier = 1f,
                                        lineHeightMultiplier = 1f,
                                        letterSpacingMultiplier = 1f,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                        DyslexiaText(
                            text = "Score: $score",
                            style = DyslexiaBodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f
                        )
                    }
                }
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
        }
    }
}