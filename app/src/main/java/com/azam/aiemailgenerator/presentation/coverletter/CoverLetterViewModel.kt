package com.azam.aiemailgenerator.presentation.coverletter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azam.aiemailgenerator.domain.model.CoverLetterHistoryItem
import com.azam.aiemailgenerator.domain.repository.CoverLetterHistoryRepository
import com.azam.aiemailgenerator.domain.usecase.GenerateCoverLetterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CoverLetterViewModel(
    private val generateCoverLetterUseCase: GenerateCoverLetterUseCase,
    private val historyRepository: CoverLetterHistoryRepository,
    private val userId: String
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<CoverLetterUiState>(CoverLetterUiState.Idle)

    val uiState: StateFlow<CoverLetterUiState> =
        _uiState.asStateFlow()

    private val _history =
        MutableStateFlow<List<CoverLetterHistoryItem>>(emptyList())

    val history: StateFlow<List<CoverLetterHistoryItem>> =
        _history.asStateFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        viewModelScope.launch {
            try {
                _history.value = historyRepository.getHistory(userId)
            } catch (e: Exception) {
                android.util.Log.e("CoverLetterHistoryDebug", "Failed to load history for userId=$userId", e)
            }
        }
    }

    fun generateCoverLetter(
        jobTitle: String,
        companyName: String,
        skills: String,
        tone: String
    ) {
        viewModelScope.launch {
            _uiState.value = CoverLetterUiState.Loading

            try {
                val result = generateCoverLetterUseCase(jobTitle, companyName, skills, tone)
                _uiState.value = CoverLetterUiState.Success(result)

                val newItem = CoverLetterHistoryItem(
                    jobTitle = jobTitle,
                    companyName = companyName,
                    skills = skills,
                    tone = tone,
                    coverLetter = result
                )

                historyRepository.saveHistoryItem(userId, newItem)

                _history.value = listOf(newItem) + _history.value

            } catch (e: Exception) {
                _uiState.value = CoverLetterUiState.Error(e.message ?: "Something went wrong")
            }
        }
    }

    fun viewHistoryItem(item: CoverLetterHistoryItem) {
        _uiState.value = CoverLetterUiState.Success(item.coverLetter)
    }
}