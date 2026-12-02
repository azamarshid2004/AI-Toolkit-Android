package com.azam.aiemailgenerator.presentation.grammar

sealed interface GrammarUiState {

    data object Idle : GrammarUiState

    data object Loading : GrammarUiState

    data class Success(
        val correctedText: String
    ) : GrammarUiState

    data class Error(
        val message: String
    ) : GrammarUiState
}