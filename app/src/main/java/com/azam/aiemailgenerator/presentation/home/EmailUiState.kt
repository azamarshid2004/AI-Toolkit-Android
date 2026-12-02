package com.azam.aiemailgenerator.presentation.home

sealed interface EmailUiState {

    data object Idle : EmailUiState

    data object Loading : EmailUiState

    data class Success(
        val email: String
    ) : EmailUiState

    data class Error(
        val message: String
    ) : EmailUiState
}