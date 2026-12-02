package com.azam.aiemailgenerator.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azam.aiemailgenerator.domain.model.EmailHistoryItem
import com.azam.aiemailgenerator.domain.repository.HistoryRepository
import com.azam.aiemailgenerator.domain.usecase.GenerateEmailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val generateEmailUseCase: GenerateEmailUseCase,
    private val historyRepository: HistoryRepository,
    private val userId: String
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<EmailUiState>(EmailUiState.Idle)

    val uiState: StateFlow<EmailUiState> =
        _uiState.asStateFlow()

    private val _history =
        MutableStateFlow<List<EmailHistoryItem>>(emptyList())

    val history: StateFlow<List<EmailHistoryItem>> =
        _history.asStateFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        viewModelScope.launch {
            try {
                _history.value = historyRepository.getHistory(userId)
            } catch (e: Exception) {
                android.util.Log.e("HistoryDebug", "Failed to load history for userId=$userId", e)
            }
        }
    }

    fun generateEmail(
        prompt: String,
        tone: String
    ) {

        viewModelScope.launch {

            _uiState.value = EmailUiState.Loading

            try {

                val email =
                    generateEmailUseCase(prompt, tone)

                _uiState.value =
                    EmailUiState.Success(email)

                val newItem = EmailHistoryItem(
                    prompt = prompt,
                    tone = tone,
                    email = email
                )

                historyRepository.saveHistoryItem(userId, newItem)

                _history.value = listOf(newItem) + _history.value

            } catch (e: Exception) {

                _uiState.value =
                    EmailUiState.Error(
                        e.message ?: "Something went wrong"
                    )
            }
        }
    }

    fun viewHistoryItem(item: EmailHistoryItem) {
        _uiState.value = EmailUiState.Success(item.email)
    }
}