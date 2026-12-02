package com.azam.aiemailgenerator.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.azam.aiemailgenerator.domain.repository.HistoryRepository
import com.azam.aiemailgenerator.domain.usecase.GenerateEmailUseCase

class HomeViewModelFactory(
    private val generateEmailUseCase: GenerateEmailUseCase,
    private val historyRepository: HistoryRepository,
    private val userId: String
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(
                generateEmailUseCase = generateEmailUseCase,
                historyRepository = historyRepository,
                userId = userId
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}