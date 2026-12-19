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
fun SubjectScreen(
    subjectId: String,
    navController: NavHostController
) {
    val subjectColor = subjectColor(subjectId)
    val subjectName = when (subjectId) {
        "mathematics" -> "Mathematics"
        "physics" -> "Physics"
        "chemistry" -> "Chemistry"
        else -> "Mathematics"
    }
    val subjectTagline = when (subjectId) {
        "mathematics" -> "Master mathematical thinking through interactive problems"
        "physics" -> "Explore the fundamental laws of our universe"
        "chemistry" -> "Discover the building blocks of matter"
        else -> "Learn and explore"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(subjectColor.copy(alpha = 0.05f)),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Top
    ) {
        ScrollableColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { navController.navigate("dashboard") },
                    modifier = Modifier.size(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    androidx.compose.material.icons.Icons.Default.ArrowBack(
                        contentDescription = "Back",
                        modifier = androidx.compose.ui.Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                DyslexiaText(
                    text = subjectName,
                    style = DyslexiaHeadlineLarge,
                    color = subjectColor,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f,
                    fontWeight = FontWeight.SemiBold
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(8.dp))

            DyslexiaText(
                text = subjectTagline,
                style = DyslexiaBodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Lessons list
            DyslexiaText(
                text = "Lessons",
                style = DyslexiaHeadlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                fontWeight = FontWeight.SemiBold
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))

            val lessons = when (subjectId) {
                "mathematics" -> listOf(
                    Pair("Basic Arithmetic", "Addition, subtraction, multiplication, division", "15 min", "Beginner"),
                    Pair("Linear Equations", "Solving for unknown values", "25 min", "Intermediate"),
                    Pair("Geometry Basics", "Shapes, angles, and measurements", "20 min", "Beginner")
                )
                "physics" -> listOf(
                    Pair("Motion & Velocity", "Speed, direction, and acceleration", "20 min", "Beginner"),
                    Pair("Newton's Laws", "Fundamental laws of motion", "25 min", "Intermediate"),
                    Pair("Energy & Work", "Kinetic and potential energy", "20 min", "Intermediate")
                )
                "chemistry" -> listOf(
                    Pair("Atomic Structure", "Protons, neutrons, and electrons", "30 min", "Intermediate"),
                    Pair("Chemical Bonding", "How atoms form molecules", "25 min", "Intermediate"),
                    Pair("Periodic Table", "Elements and their properties", "20 min", "Beginner")
                )
                else -> emptyList()
            }

            lessons.forEach { lesson ->
                LessonCard(
                    title = lesson.first,
                    subtitle = lesson.second,
                    duration = lesson.third,
                    difficulty = lesson.fourth,
                    isCompleted = false,
                    onClick = {
                        navController.navigate("lesson/${subjectId}/${lesson.first.replace(" ", "_")}")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))
        }
    }
}