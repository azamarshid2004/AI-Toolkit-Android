package com.azam.aiemailgenerator.presentation.summarizer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azam.aiemailgenerator.domain.model.SummaryHistoryItem
import com.azam.aiemailgenerator.domain.repository.SummaryHistoryRepository
import com.azam.aiemailgenerator.domain.usecase.SummarizeTextUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SummaryViewModel(
    private val summarizeTextUseCase: SummarizeTextUseCase,
    private val historyRepository: SummaryHistoryRepository,
    private val userId: String
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<SummaryUiState>(SummaryUiState.Idle)

    val uiState: StateFlow<SummaryUiState> =
        _uiState.asStateFlow()

    private val _history =
        MutableStateFlow<List<SummaryHistoryItem>>(emptyList())

    val history: StateFlow<List<SummaryHistoryItem>> =
        _history.asStateFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        viewModelScope.launch {
            try {
                _history.value = historyRepository.getHistory(userId)
            } catch (e: Exception) {
                android.util.Log.e("SummaryHistoryDebug", "Failed to load history for userId=$userId", e)
            }
        }
    }

    fun summarizeText(text: String) {
        viewModelScope.launch {
            _uiState.value = SummaryUiState.Loading

            try {
                val result = summarizeTextUseCase(text)
                _uiState.value = SummaryUiState.Success(result)

                val newItem = SummaryHistoryItem(
                    originalText = text,
                    summary = result
                )

                historyRepository.saveHistoryItem(userId, newItem)

                _history.value = listOf(newItem) + _history.value

            } catch (e: Exception) {
                _uiState.value = SummaryUiState.Error(e.message ?: "Something went wrong")
            }
        }
    }

    fun viewHistoryItem(item: SummaryHistoryItem) {
        _uiState.value = SummaryUiState.Success(item.summary)
    }
}