package com.lumora.learning.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.size
import com.lumora.learning.ui.theme.*
import androidx.compose.material.icons.Icons

// Subject card component
@Composable
fun SubjectCard(
    subjectId: String,
    title: String,
    subtitle: String,
    icon: String,
    isSelected: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val color = subjectColor(subjectId)
    val bgColor = if (isSelected) color.copy(alpha = 0.15f) else Color.White

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(140.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = bgColor
        ),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            2.dp,
            if (isSelected) color else Color(0xFFE5E7EB)
        ),
        elevation = if (isSelected) 8.dp else 2.dp
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {
            Text(
                text = icon,
                fontSize = 32.sp
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(12.dp))
            DyslexiaText(
                text = title,
                style = DyslexiaHeadingSmall,
                color = if (isSelected) color else MaterialTheme.colorScheme.onSurface,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                fontWeight = FontWeight.SemiBold
            )
            DyslexiaText(
                text = subtitle,
                style = DyslexiaCaption,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                maxLines = 2
            )
        }
    }
}

// Lesson card component
@Composable
fun LessonCard(
    title: String,
    subtitle: String,
    duration: String,
    difficulty: String,
    isCompleted: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().height(72.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = 2.dp
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                verticalArrangement = Alignment.CenterVertically
            ) {
                DyslexiaText(
                    text = title,
                    style = DyslexiaHeadingSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f,
                    fontWeight = FontWeight.SemiBold
                )
                DyslexiaText(
                    text = subtitle,
                    style = DyslexiaCaption,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f,
                    maxLines = 2
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                verticalArrangement = Alignment.CenterVertically,
                horizontalAlignment = Alignment.End
            ) {
                DyslexiaText(
                    text = duration,
                    style = DyslexiaCaption,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f
                )
                if (isCompleted) {
                    DyslexiaText(
                        text = "✓",
                        style = DyslexiaCaption,
                        color = Color(0xFF10B981),
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = FontWeight.SemiBold
                    )
                } else {
                    DyslexiaText(
                        text = "›",
                        style = DyslexiaCaption,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f
                    )
                }
            }
        }
    }
}

// Stat card component
@Composable
fun StatCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Alignment.CenterVertically,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DyslexiaText(
                text = value,
                style = DyslexiaHeadingMedium,
                color = color,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                fontWeight = FontWeight.SemiBold
            )
            DyslexiaText(
                text = title,
                style = DyslexiaCaption,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f
            )
        }
    }
}

// Quiz option card
@Composable
fun QuizOptionCard(
    text: String,
    isSelected: Boolean = false,
    isCorrect: Boolean = false,
    isIncorrect: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor = when {
        isCorrect -> Color(0xFF10B981).copy(alpha = 0.2f)
        isIncorrect -> Color(0xFFEF4444).copy(alpha = 0.2f)
        isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
        else -> MaterialTheme.colorScheme.surface
    }
    val borderColor = when {
        isCorrect -> Color(0xFF10B981)
        isIncorrect -> Color(0xFFEF4444)
        isSelected -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = bgColor
        ),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            2.dp,
            borderColor
        ),
        elevation = if (isSelected || isCorrect || isIncorrect) 4.dp else 2.dp
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            DyslexiaText(
                text = text,
                style = DyslexiaBodyMedium,
                color = if (isSelected || isCorrect || isIncorrect)
                    MaterialTheme.colorScheme.onSurface
                else MaterialTheme.colorScheme.onSurfaceVariant,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f
            )
            if (isCorrect) {
                androidx.compose.material.icons.filled.CheckCircle(
                    tint = Color(0xFF10B981),
                    modifier = Modifier.size(24.dp),
                    contentDescription = "Correct"
                )
            } else if (isIncorrect) {
                androidx.compose.material.icons.filled.Close(
                    tint = Color(0xFFEF4444),
                    modifier = Modifier.size(24.dp),
                    contentDescription = "Incorrect"
                )
            }
        }
    }
}

// Primary button
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(56.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = ButtonDefaults.elevation(4.dp)
    ) {
        DyslexiaText(
            text = text,
            style = DyslexiaBodyMedium,
            color = MaterialTheme.colorScheme.onPrimary,
            fontSizeMultiplier = 1f,
            lineHeightMultiplier = 1f,
            letterSpacingMultiplier = 1f,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// Secondary button
@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(56.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
    ) {
        DyslexiaText(
            text = text,
            style = DyslexiaBodyMedium,
            color = MaterialTheme.colorScheme.primary,
            fontSizeMultiplier = 1f,
            lineHeightMultiplier = 1f,
            letterSpacingMultiplier = 1f,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// Toggle row for settings
@Composable
fun PreferenceRow(
    title: String,
    subtitle: String?,
    isOn: Boolean,
    onToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DyslexiaText(
                text = title,
                style = DyslexiaBodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f
            )
            subtitle?.let {
                DyslexiaText(
                    text = it,
                    style = DyslexiaCaption,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSizeMultiplier = 1f,
                    lineHeightMultiplier = 1f,
                    letterSpacingMultiplier = 1f
                )
            }
        }
        Checkbox(
            checked = isOn,
            onCheckedChange = { onToggle(it) },
            colors = CheckboxDefaults.colors(
                checkedColor = MaterialTheme.colorScheme.primary,
                uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
    Divider(modifier = Modifier.fillMaxWidth())
}

// Selection chip row
@Composable
fun SelectionRow(
    title: String,
    options: List<String>,
    current: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        DyslexiaText(
            text = title,
            style = DyslexiaBodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSizeMultiplier = 1f,
            lineHeightMultiplier = 1f,
            letterSpacingMultiplier = 1f
        )
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
        ) {
            options.forEach { option ->
                val isSelected = option == current
                OutlinedButton(
                    onClick = { onSelect(option) },
                    modifier = Modifier.size(70.dp, 36.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surface,
                        contentColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    ),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        1.dp,
                        if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    DyslexiaText(
                        text = option,
                        style = DyslexiaCaption,
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                        fontSizeMultiplier = 1f,
                        lineHeightMultiplier = 1f,
                        letterSpacingMultiplier = 1f,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            }
        }
    }
}