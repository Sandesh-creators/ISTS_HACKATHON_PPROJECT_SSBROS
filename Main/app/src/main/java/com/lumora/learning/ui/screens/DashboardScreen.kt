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
fun DashboardScreen(navController: NavHostController) {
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
            // Greeting section
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                DyslexiaText(
                    text = "Good morning, learner!",
                    style = DyslexiaHeadlineLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f,
                    fontWeight = FontWeight.SemiBold
                )
                DyslexiaText(
                    text = "Ready to learn something new today?",
                    style = DyslexiaBodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Stats row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                StatCard(
                    title = "Learning Streak",
                    value = "5 days",
                    color = Color(0xFF10B981),
                    modifier = Modifier.weight(1f)
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(12.dp))
                StatCard(
                    title = "Total Points",
                    value = "150 pts",
                    color = Color(0xFF3B82F6),
                    modifier = Modifier.weight(1f)
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Continue learning section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                elevation = 0.dp
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    DyslexiaText(
                        text = "Continue Learning",
                        style = DyslexiaHeadlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = FontWeight.SemiBold
                    )
                    DyslexiaText(
                        text = "Pick up where you left off",
                        style = DyslexiaBodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                    PrimaryButton(
                        text = "Get Started",
                        onClick = {
                            navController.navigate("subjects")
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    )
                }
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Subjects section
            DyslexiaText(
                text = "Subjects",
                style = DyslexiaHeadingMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                fontWeight = FontWeight.SemiBold
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
            ) {
                SubjectCard(
                    subjectId = "mathematics",
                    title = "Mathematics",
                    subtitle = "Master mathematical thinking",
                    icon = "📐",
                    isSelected = false,
                    onClick = {
                        navController.navigate("subject/mathematics")
                    },
                    modifier = Modifier.weight(1f)
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(12.dp))
                SubjectCard(
                    subjectId = "physics",
                    title = "Physics",
                    subtitle = "Explore the laws of universe",
                    icon = "⚛️",
                    isSelected = false,
                    onClick = {
                        navController.navigate("subject/physics")
                    },
                    modifier = Modifier.weight(1f)
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(12.dp))
                SubjectCard(
                    subjectId = "chemistry",
                    title = "Chemistry",
                    subtitle = "Discover building blocks of matter",
                    icon = "⚗️",
                    isSelected = false,
                    onClick = {
                        navController.navigate("subject/chemistry")
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Educational games section
            DyslexiaText(
                text = "Educational Games",
                style = DyslexiaHeadingMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                fontWeight = FontWeight.SemiBold
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
            ) {
                SubjectCard(
                    subjectId = "equation_builder",
                    title = "Equation Builder",
                    subtitle = "Solve math equations",
                    icon = "🧮",
                    isSelected = false,
                    onClick = {
                        navController.navigate("game/equation_builder")
                    },
                    modifier = Modifier.weight(1f)
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(12.dp))
                SubjectCard(
                    subjectId = "physics_challenge",
                    title = "Physics Challenge",
                    subtitle = "Test physics knowledge",
                    icon = "🎯",
                    isSelected = false,
                    onClick = {
                        navController.navigate("game/physics_challenge")
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
        }
    }
}