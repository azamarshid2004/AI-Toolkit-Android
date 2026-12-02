package com.azam.aiemailgenerator.domain.usecase

import com.azam.aiemailgenerator.domain.repository.AiTextRepository

class FixGrammarUseCase(
    private val repository: AiTextRepository
) {
    suspend operator fun invoke(text: String): String {

        val instruction = """
            Correct the grammar, spelling, and clarity of the following text.
            Preserve the original meaning and tone as closely as possible.
            Return only the corrected text, no preamble or explanation.

            Text:
            $text
        """.trimIndent()

        return repository.generateText(instruction)
    }
}