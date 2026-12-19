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
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.size
import com.lumora.learning.ui.components.*
import com.lumora.learning.ui.theme.*
import androidx.navigation.NavHostController

@Composable
fun LessonScreen(subjectId: String, lessonId: String, navController: NavHostController) {
    val lessonContent = when (lessonTitle(subjectId)) {
        "Basic Arithmetic" -> listOf(
            "Addition" to "Combining two or more numbers to get a total sum. For example, 3 + 5 = 8 means that if you have 3 apples and get 5 more, you will have 8 apples total.",
            "Subtraction" to "Finding the difference between two numbers. For example, 10 - 4 = 6 means that if you start with 10 apples and give away 4, you will have 6 apples remaining.",
            "Multiplication" to "Repeated addition of the same number. For example, 4 × 3 = 12 means adding 4 three times: 4 + 4 + 4 = 12.",
            "Division" to "Splitting a number into equal parts. For example, 12 ÷ 3 = 4 means dividing 12 items into 3 equal groups of 4 items each."
        )
        "Linear_Equations" -> listOf(
            "Equation Basics" to "An equation states that two expressions are equal. x + 5 = 12 means 'what number plus 5 equals 12?' The answer is 7 because 7 + 5 = 12.",
            "Solving Steps" to "To solve x + 5 = 12, subtract 5 from both sides: x = 12 - 5 = 7. Whatever you do to one side, you must do to the other.",
            "Variables" to "Variables represent unknown values. The letter x stands for a number we need to find."
        )
        "Motion_&_Velocity" -> listOf(
            "Understanding Motion" to "Objects in motion change their position relative to a reference point. A car driving down the street is in motion.",
            "Velocity Concepts" to "Velocity is speed with a direction. A car moving 60 mph east has a specific velocity.",
            "Acceleration" to "Acceleration is the rate of change of velocity. When a car speeds up, slows down, or changes direction, it is accelerating."
        )
        "Atomic_Structure" -> listOf(
            "The Nucleus" to "The atom's center contains protons (positive) and neutrons (neutral). Protons give the atom its identity.",
            "Electron Orbitals" to "Electrons orbit the nucleus in shells. Electrons are negatively charged and occupy regions around the nucleus called orbitals.",
            "Chemical Bonding" to "Atoms bond to form molecules by sharing or transferring electrons to achieve stable electron configurations."
        )
        else -> listOf(
            "Introduction" to "Welcome to this lesson. Let's explore the concepts together.",
            "Key Concepts" to "Understanding the fundamental principles is essential for mastery.",
            "Practice" to "Apply what you've learned through interactive exercises."
        )
    }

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
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { navController.navigate("subject/$subjectId") },
                    modifier = Modifier.size(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    androidx.compose.material.icons.Icons.Default.ArrowBack(
                        contentDescription = "Back",
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                DyslexiaText(
                    text = lessonId.replace("_", " ").capitalize(),
                    style = DyslexiaHeadlineLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f,
                    fontWeight = FontWeight.SemiBold
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(8.dp))

            Divider(modifier = Modifier.fillMaxWidth())

            // Lesson content
            for ((stepTitle, stepContent) in lessonContent) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        verticalArrangement = Alignment.Center
                    ) {
                        Text(
                            text = stepTitle,
                            style = DyslexiaHeadingSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                                .semantics {
                                    contentDescription = stepTitle
                                }
                        )
                        DyslexiaText(
                            text = stepContent,
                            style = DyslexiaBodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f,
                            maxLines = Int.MAX_VALUE
                        )
                    }
                }
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            PrimaryButton(
                text = "Take Knowledge Check",
                onClick = {
                    navController.navigate("quiz/${subjectId}/${lessonId}")
                },
                modifier = Modifier.fillMaxWidth().height(56.dp)
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

private fun lessonTitle(subjectId: String): String {
    return when (subjectId) {
        "mathematics" -> "Basic Arithmetic"
        "physics" -> "Motion_&_Velocity"
        "chemistry" -> "Atomic_Structure"
        else -> "Basic Arithmetic"
    }
}