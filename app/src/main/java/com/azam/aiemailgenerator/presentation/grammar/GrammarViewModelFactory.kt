package com.azam.aiemailgenerator.presentation.grammar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.azam.aiemailgenerator.domain.repository.GrammarHistoryRepository
import com.azam.aiemailgenerator.domain.usecase.FixGrammarUseCase

class GrammarViewModelFactory(
    private val fixGrammarUseCase: FixGrammarUseCase,
    private val historyRepository: GrammarHistoryRepository,
    private val userId: String
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GrammarViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return GrammarViewModel(
                fixGrammarUseCase = fixGrammarUseCase,
                historyRepository = historyRepository,
                userId = userId
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}