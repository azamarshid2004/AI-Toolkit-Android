package com.azam.aiemailgenerator.domain.usecase

import com.azam.aiemailgenerator.domain.repository.EmailRepository

class GenerateEmailUseCase(
    private val repository: EmailRepository
) {
    suspend operator fun invoke(prompt: String, tone: String): String {
        return repository.generateEmail(prompt, tone)
    }
}