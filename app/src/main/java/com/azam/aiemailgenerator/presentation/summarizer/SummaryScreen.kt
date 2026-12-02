package com.azam.aiemailgenerator.presentation.summarizer

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Summarize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.azam.aiemailgenerator.di.AppModule
import com.azam.aiemailgenerator.domain.usecase.SummarizeTextUseCase
import com.azam.aiemailgenerator.presentation.components.CopyShareRow
import com.azam.aiemailgenerator.presentation.components.EmptyStateDisplay
import com.azam.aiemailgenerator.presentation.components.HistoryDrawerHeader
import com.azam.aiemailgenerator.presentation.components.HistoryEmptyState
import com.azam.aiemailgenerator.presentation.components.LabeledTextField
import com.azam.aiemailgenerator.presentation.components.PrimaryGradientButton
import com.azam.aiemailgenerator.presentation.components.ResultCard
import com.azam.aiemailgenerator.presentation.components.ToolBottomBar
import com.azam.aiemailgenerator.presentation.components.ToolTopBar
import kotlinx.coroutines.launch

@Composable
fun SummaryScreen(navController: NavHostController) {

    val viewModel: SummaryViewModel = viewModel(
        factory = SummaryViewModelFactory(
            summarizeTextUseCase = SummarizeTextUseCase(AppModule.aiTextRepository),
            historyRepository = AppModule.summaryHistoryRepository,
            userId = AppModule.authRepository.getCurrentUserId() ?: ""
        )
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val history by viewModel.history.collectAsStateWithLifecycle()

    var inputText by remember { mutableStateOf("") }
    var showResult by remember { mutableStateOf(false) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerContainerColor = MaterialTheme.colorScheme.surface) {
                HistoryDrawerHeader("Summary History")

                if (history.isEmpty()) {
                    HistoryEmptyState(
                        icon = Icons.Default.History,
                        title = "No summaries yet",
                        subtitle = "Summarized text will show up here"
                    )
                } else {
                    history.forEach { item ->
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = item.originalText.take(40) +
                                            if (item.originalText.length > 40) "..." else ""
                                )
                            },
                            selected = false,
                            onClick = {
                                viewModel.viewHistoryItem(item)
                                showResult = true
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            ToolTopBar(
                title = "Text Summarizer",
                onBack = {
                    if (showResult) showResult = false else navController.popBackStack()
                },
                onHistoryClick = { scope.launch { drawerState.open() } }
            )

            Crossfade(
                targetState = showResult,
                modifier = Modifier.weight(1f),
                label = "summary_crossfade"
            ) { isShowingResult ->

                if (!isShowingResult) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = "Summarize in seconds.",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                        Text(
                            text = "Paste your text and get a concise summary instantly.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        LabeledTextField(
                            label = "Your Text",
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = "Paste your text here...",
                            singleLine = false,
                            minLines = 6,
                            topPadding = 24.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Text(
                            text = "${inputText.length} characters",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            textAlign = TextAlign.End
                        )

                        PrimaryGradientButton(
                            text = "Summarize Text",
                            icon = Icons.Default.AutoAwesome,
                            onClick = {
                                showResult = true
                                viewModel.summarizeText(inputText)
                            },
                            enabled = inputText.isNotBlank(),
                            modifier = Modifier.padding(top = 16.dp, bottom = 20.dp)
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Crossfade(
                            targetState = uiState,
                            label = "summary_state_crossfade"
                        ) { state ->
                            when (state) {

                                is SummaryUiState.Idle -> {
                                    EmptyStateDisplay(
                                        icon = Icons.Default.Summarize,
                                        message = "Your summary will appear here"
                                    )
                                }

                                is SummaryUiState.Loading -> {
                                    CircularProgressIndicator(
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(top = 24.dp)
                                    )
                                }

                                is SummaryUiState.Success -> {
                                    val context = LocalContext.current

                                    Column {
                                        Text(
                                            text = "Here's your summary ✨",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
                                        )

                                        ResultCard(content = state.summary)

                                        Spacer(modifier = Modifier.height(16.dp))

                                        CopyShareRow(
                                            onCopy = { copyToClipboard(context, state.summary) },
                                            onShare = { shareText(context, state.summary) }
                                        )

                                        PrimaryGradientButton(
                                            text = "Back to Text Summarizer",
                                            onClick = { showResult = false },
                                            modifier = Modifier.padding(top = 20.dp, bottom = 20.dp)
                                        )
                                    }
                                }

                                is SummaryUiState.Error -> {
                                    Column {
                                        Text(
                                            text = state.message,
                                            color = MaterialTheme.colorScheme.error,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(top = 24.dp)
                                        )

                                        PrimaryGradientButton(
                                            text = "Retry",
                                            onClick = { viewModel.summarizeText(inputText) },
                                            modifier = Modifier.padding(top = 16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            ToolBottomBar(onHistoryClick = { scope.launch { drawerState.open() } })
        }
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val clipboardManager =
        context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Summary", text)
    clipboardManager.setPrimaryClip(clip)
}

private fun shareText(context: Context, text: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(sendIntent, "Share summary via"))
}