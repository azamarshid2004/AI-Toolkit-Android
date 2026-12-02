package com.azam.aiemailgenerator.presentation.coverletter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.azam.aiemailgenerator.domain.repository.CoverLetterHistoryRepository
import com.azam.aiemailgenerator.domain.usecase.GenerateCoverLetterUseCase

class CoverLetterViewModelFactory(
    private val generateCoverLetterUseCase: GenerateCoverLetterUseCase,
    private val historyRepository: CoverLetterHistoryRepository,
    private val userId: String
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CoverLetterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CoverLetterViewModel(
                generateCoverLetterUseCase = generateCoverLetterUseCase,
                historyRepository = historyRepository,
                userId = userId
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}