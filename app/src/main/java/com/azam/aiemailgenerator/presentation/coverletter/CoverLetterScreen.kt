package com.azam.aiemailgenerator.presentation.coverletter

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
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.azam.aiemailgenerator.di.AppModule
import com.azam.aiemailgenerator.domain.usecase.GenerateCoverLetterUseCase
import com.azam.aiemailgenerator.presentation.components.CopyShareRow
import com.azam.aiemailgenerator.presentation.components.EmptyStateDisplay
import com.azam.aiemailgenerator.presentation.components.HistoryDrawerHeader
import com.azam.aiemailgenerator.presentation.components.HistoryEmptyState
import com.azam.aiemailgenerator.presentation.components.LabeledDropdown
import com.azam.aiemailgenerator.presentation.components.LabeledTextField
import com.azam.aiemailgenerator.presentation.components.PrimaryGradientButton
import com.azam.aiemailgenerator.presentation.components.ResultCard
import com.azam.aiemailgenerator.presentation.components.ToolBottomBar
import com.azam.aiemailgenerator.presentation.components.ToolTopBar
import kotlinx.coroutines.launch

private val tones = listOf("Professional", "Casual", "Formal")

@Composable
fun CoverLetterScreen(navController: NavHostController) {

    val viewModel: CoverLetterViewModel = viewModel(
        factory = CoverLetterViewModelFactory(
            generateCoverLetterUseCase = GenerateCoverLetterUseCase(AppModule.aiTextRepository),
            historyRepository = AppModule.coverLetterHistoryRepository,
            userId = AppModule.authRepository.getCurrentUserId() ?: ""
        )
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val history by viewModel.history.collectAsStateWithLifecycle()

    var jobTitle by remember { mutableStateOf("") }
    var companyName by remember { mutableStateOf("") }
    var skills by remember { mutableStateOf("") }
    var selectedTone by remember { mutableStateOf(tones.first()) }
    var showResult by remember { mutableStateOf(false) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerContainerColor = MaterialTheme.colorScheme.surface) {
                HistoryDrawerHeader("Cover Letter History")

                if (history.isEmpty()) {
                    HistoryEmptyState(
                        icon = Icons.Default.History,
                        title = "No cover letters yet",
                        subtitle = "Generated cover letters will show up here"
                    )
                } else {
                    history.forEach { item ->
                        NavigationDrawerItem(
                            label = { Text("${item.tone} — ${item.jobTitle} at ${item.companyName}") },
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
                title = "Cover Letter",
                onBack = {
                    if (showResult) showResult = false else navController.popBackStack()
                },
                onHistoryClick = { scope.launch { drawerState.open() } }
            )

            Crossfade(
                targetState = showResult,
                modifier = Modifier.weight(1f),
                label = "cover_letter_crossfade"
            ) { isShowingResult ->

                if (!isShowingResult) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = "Tell us about the role.",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                        Text(
                            text = "Provide details and we'll craft the perfect cover letter.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        LabeledTextField(
                            label = "Role / Position",
                            value = jobTitle,
                            onValueChange = { jobTitle = it },
                            placeholder = "e.g. Android Developer",
                            topPadding = 24.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        LabeledTextField(
                            label = "Organization",
                            value = companyName,
                            onValueChange = { companyName = it },
                            placeholder = "e.g. Google",
                            topPadding = 16.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        LabeledTextField(
                            label = "Key Skills / Experience",
                            value = skills,
                            onValueChange = { skills = it },
                            placeholder = "e.g. Kotlin, Android, Firebase...",
                            topPadding = 16.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        LabeledDropdown(
                            label = "Tone",
                            selected = selectedTone,
                            options = tones,
                            onSelected = { selectedTone = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp)
                        )

                        PrimaryGradientButton(
                            text = "Generate Cover Letter",
                            icon = Icons.Default.AutoAwesome,
                            onClick = {
                                showResult = true
                                viewModel.generateCoverLetter(jobTitle, companyName, skills, selectedTone)
                            },
                            enabled = jobTitle.isNotBlank() && companyName.isNotBlank() && skills.isNotBlank(),
                            modifier = Modifier.padding(top = 20.dp, bottom = 20.dp)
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
                            label = "cover_letter_state_crossfade"
                        ) { state ->
                            when (state) {

                                is CoverLetterUiState.Idle -> {
                                    EmptyStateDisplay(
                                        icon = Icons.Default.Description,
                                        message = "Your cover letter will appear here"
                                    )
                                }

                                is CoverLetterUiState.Loading -> {
                                    CircularProgressIndicator(
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(top = 24.dp)
                                    )
                                }

                                is CoverLetterUiState.Success -> {
                                    val context = LocalContext.current

                                    Column {
                                        Text(
                                            text = "Here's your generated result ✨",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
                                        )

                                        ResultCard(content = state.coverLetter)

                                        Spacer(modifier = Modifier.height(16.dp))

                                        CopyShareRow(
                                            onCopy = { copyToClipboard(context, state.coverLetter) },
                                            onShare = { shareText(context, state.coverLetter) }
                                        )

                                        PrimaryGradientButton(
                                            text = "Back to Cover Letter",
                                            onClick = { showResult = false },
                                            modifier = Modifier.padding(top = 20.dp, bottom = 20.dp)
                                        )
                                    }
                                }

                                is CoverLetterUiState.Error -> {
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
                                            onClick = {
                                                viewModel.generateCoverLetter(jobTitle, companyName, skills, selectedTone)
                                            },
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
    val clip = ClipData.newPlainText("Generated Cover Letter", text)
    clipboardManager.setPrimaryClip(clip)
}

private fun shareText(context: Context, text: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(sendIntent, "Share cover letter via"))
}