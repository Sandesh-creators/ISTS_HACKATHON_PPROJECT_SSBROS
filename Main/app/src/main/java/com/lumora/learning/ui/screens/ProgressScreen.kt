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
fun ProgressScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        ScrollableColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Header
            DyslexiaText(
                text = "My Progress",
                style = DyslexiaHeadlineLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                fontWeight = FontWeight.SemiBold
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Streak card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = RoundedCornerShape(16.dp),
                elevation = 4.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔥",
                        fontSize = 48f
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(16.dp))
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        DyslexiaText(
                            text = "Learning Streak",
                            style = DyslexiaBodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f,
                            fontWeight = FontWeight.SemiBold
                        )
                        DyslexiaText(
                            text = "5 consecutive days",
                            style = DyslexiaCaption,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f
                        )
                    }
                }
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Stats cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                statCard("Lessons Completed", "3", Color.parseColor("#FF3B82F6"))
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(12.dp))
                statCard("Total Points", "150 pts", Color.parseColor("#FF10B981"))
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            // Achievements
            DyslexiaText(
                text = "Achievements",
                style = DyslexiaHeadingMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                fontWeight = FontWeight.SemiBold
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = RoundedCornerShape(12.dp),
                elevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🏆",
                        fontSize = 32f
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(16.dp))
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        DyslexiaText(
                            text = "First Steps",
                            style = DyslexiaBodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSizeMultiplier = 1f,
                            lineHeightMultiplier = 1f,
                            letterSpacingMultiplier = 1f,
                            fontWeight = FontWeight.SemiBold
                        )
                        DyslexiaText(
                            text = "Complete your first lesson",
                            style = DyslexiaCaption,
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

private fun statCard(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
): LinearLayout {
    val card = CardView(Modifier.context)
    card.setCardBackgroundColor(Color.parseColor("#FFFFFFFF"))
    card.radius = 12f
    card.elevation = 4f

    val lp = LinearLayout.LayoutParams(0, 120, 1f)
    lp.setMargins(4, 0, 4, 0)
    card.layoutParams = lp

    val inner = LinearLayout(Modifier.context)
    inner.orientation = LinearLayout.VERTICAL
    inner.gravity = Gravity.CENTER
    inner.setPadding(16, 16, 16, 16)

    val valTv = TextView(Modifier.context)
    valTv.text = value
    valTv.textSize = 20f
    valTv.setTextColor(color)
    valTv.typeface = android.graphics.Typeface.create(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD)

    val labelTv = TextView(Modifier.context)
    labelTv.text = label
    labelTv.textSize = 12f
    labelTv.setTextColor(Color.parseColor("#FF6B7280"))

    inner.addView(valTv)
    inner.addView(labelTv)
    card.addView(inner)
    return card
}