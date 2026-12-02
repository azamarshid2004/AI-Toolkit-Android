package com.azam.aiemailgenerator.domain.usecase

import com.azam.aiemailgenerator.domain.repository.AiTextRepository

class SummarizeTextUseCase(
    private val repository: AiTextRepository
) {
    suspend operator fun invoke(text: String): String {

        val instruction = """
            Summarize the following text clearly and concisely, capturing the key points.
            Return only the summary, no preamble or explanation.

            Text:
            $text
        """.trimIndent()

        return repository.generateText(instruction)
    }
}