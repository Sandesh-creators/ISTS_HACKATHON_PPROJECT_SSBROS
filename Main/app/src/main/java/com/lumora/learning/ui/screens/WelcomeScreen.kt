package com.lumora.learning.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lumora.learning.ui.components.*
import com.lumora.learning.ui.theme.*
import androidx.navigation.NavHostController

@Composable
fun WelcomeScreen(
    onGetStarted: () -> Unit,
    navController: androidx.navigation.NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // App icon
            Text(
                text = "🌟",
                fontSize = 80.sp,
                textAlign = androidx.compose.ui.text.TextAlign.Center
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Lumora",
                fontSize = 48f,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = androidx.compose.ui.text.TextAlign.Center
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Learn differently. Shine brilliantly.",
                style = DyslexiaBodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                textAlign = androidx.compose.ui.text.TextAlign.Center
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "An inclusive, interactive educational platform designed to make learning accessible and enjoyable for students with dyslexia and other learning differences.",
                style = DyslexiaBodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSizeMultiplier = 1f,
                lineHeightMultiplier = 1f,
                letterSpacingMultiplier = 1f,
                textAlign = androidx.compose.ui.text.TextAlign.Center,
                maxLines = 4
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))

            PrimaryButton(
                text = "Get Started",
                onClick = onGetStarted,
                modifier = Modifier.fillMaxWidth().height(56.dp)
            )
        }
    }
}