package com.azam.aiemailgenerator.presentation.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Summarize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.azam.aiemailgenerator.di.AppModule
import com.azam.aiemailgenerator.presentation.components.DashboardToolCard
import com.azam.aiemailgenerator.presentation.navigation.Routes
import com.azam.aiemailgenerator.ui.theme.CoverLetterCardGradient
import com.azam.aiemailgenerator.ui.theme.EmailCardGradient
import com.azam.aiemailgenerator.ui.theme.ErrorRed
import com.azam.aiemailgenerator.ui.theme.GrammarCardGradient
import com.azam.aiemailgenerator.ui.theme.SummarizerCardGradient

private data class ToolItem(
    val name: String,
    val description: String,
    val icon: ImageVector,
    val gradient: Brush,
    val route: String
)

@Composable
fun DashboardScreen(navController: NavHostController) {

    val tools = listOf(
        ToolItem(
            name = "Email Generator",
            description = "Create professional, context-aware emails in seconds.",
            icon = Icons.Default.Email,
            gradient = EmailCardGradient,
            route = Routes.EMAIL_TOOL
        ),
        ToolItem(
            name = "Cover Letter",
            description = "Create tailored cover letters for your next opportunity.",
            icon = Icons.Default.Description,
            gradient = CoverLetterCardGradient,
            route = Routes.COVER_LETTER_TOOL
        ),
        ToolItem(
            name = "Grammar Fix",
            description = "Improve clarity, grammar and professionalism.",
            icon = Icons.Default.Spellcheck,
            gradient = GrammarCardGradient,
            route = Routes.GRAMMAR_TOOL
        ),
        ToolItem(
            name = "Text Summarizer",
            description = "Turn long text into concise, easy-to-read summaries.",
            icon = Icons.Default.Summarize,
            gradient = SummarizerCardGradient,
            route = Routes.SUMMARIZER_TOOL
        )
    )

    val userEmail = AppModule.authRepository.getCurrentUserEmail()
    val displayName = userEmail
        ?.substringBefore("@")
        ?.replaceFirstChar { it.uppercase() }
        ?: "there"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Good Evening, $displayName \uD83D\uDC4B",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "What would you like to create today?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Text(
                text = "Logout",
                color = ErrorRed,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier
                    .padding(start = 12.dp)
                    .wrapContentWidth()
                    .border(1.dp, ErrorRed.copy(alpha = 0.5f), RoundedCornerShape(50))
                    .clickable {
                        AppModule.authRepository.logout()
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(tools) { tool ->
                DashboardToolCard(
                    icon = tool.icon,
                    title = tool.name,
                    description = tool.description,
                    gradient = tool.gradient,
                    onClick = { navController.navigate(tool.route) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.8f)
                )
            }
        }
    }
}