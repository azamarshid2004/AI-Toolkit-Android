package com.azam.aiemailgenerator.presentation.summarizer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.azam.aiemailgenerator.domain.repository.SummaryHistoryRepository
import com.azam.aiemailgenerator.domain.usecase.SummarizeTextUseCase

class SummaryViewModelFactory(
    private val summarizeTextUseCase: SummarizeTextUseCase,
    private val historyRepository: SummaryHistoryRepository,
    private val userId: String
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SummaryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SummaryViewModel(
                summarizeTextUseCase = summarizeTextUseCase,
                historyRepository = historyRepository,
                userId = userId
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}