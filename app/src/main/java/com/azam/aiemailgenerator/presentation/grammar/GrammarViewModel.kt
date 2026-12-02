package com.azam.aiemailgenerator.presentation.grammar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azam.aiemailgenerator.domain.model.GrammarHistoryItem
import com.azam.aiemailgenerator.domain.repository.GrammarHistoryRepository
import com.azam.aiemailgenerator.domain.usecase.FixGrammarUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GrammarViewModel(
    private val fixGrammarUseCase: FixGrammarUseCase,
    private val historyRepository: GrammarHistoryRepository,
    private val userId: String
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<GrammarUiState>(GrammarUiState.Idle)

    val uiState: StateFlow<GrammarUiState> =
        _uiState.asStateFlow()

    private val _history =
        MutableStateFlow<List<GrammarHistoryItem>>(emptyList())

    val history: StateFlow<List<GrammarHistoryItem>> =
        _history.asStateFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        viewModelScope.launch {
            try {
                _history.value = historyRepository.getHistory(userId)
            } catch (e: Exception) {
                android.util.Log.e("GrammarHistoryDebug", "Failed to load history for userId=$userId", e)
            }
        }
    }

    fun fixGrammar(text: String) {
        viewModelScope.launch {
            _uiState.value = GrammarUiState.Loading

            try {
                val result = fixGrammarUseCase(text)
                _uiState.value = GrammarUiState.Success(result)

                val newItem = GrammarHistoryItem(
                    originalText = text,
                    correctedText = result
                )

                historyRepository.saveHistoryItem(userId, newItem)

                _history.value = listOf(newItem) + _history.value

            } catch (e: Exception) {
                _uiState.value = GrammarUiState.Error(e.message ?: "Something went wrong")
            }
        }
    }

    fun viewHistoryItem(item: GrammarHistoryItem) {
        _uiState.value = GrammarUiState.Success(item.correctedText)
    }
}