package com.azam.aiemailgenerator.presentation.summarizer

sealed interface SummaryUiState {

    data object Idle : SummaryUiState

    data object Loading : SummaryUiState

    data class Success(
        val summary: String
    ) : SummaryUiState

    data class Error(
        val message: String
    ) : SummaryUiState
}