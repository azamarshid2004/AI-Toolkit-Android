package com.azam.aiemailgenerator.presentation.coverletter

sealed interface CoverLetterUiState {

    data object Idle : CoverLetterUiState

    data object Loading : CoverLetterUiState

    data class Success(
        val coverLetter: String
    ) : CoverLetterUiState

    data class Error(
        val message: String
    ) : CoverLetterUiState
}