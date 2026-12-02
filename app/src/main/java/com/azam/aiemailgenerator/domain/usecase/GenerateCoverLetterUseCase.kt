package com.azam.aiemailgenerator.domain.usecase

import com.azam.aiemailgenerator.domain.repository.AiTextRepository

class GenerateCoverLetterUseCase(
    private val repository: AiTextRepository
) {
    suspend operator fun invoke(
        jobTitle: String,
        companyName: String,
        skills: String,
        tone: String
    ): String {

        val instruction = """
            Write a cover letter for the position of $jobTitle at $companyName.
            Highlight these skills and experience: $skills.
            Write it in a $tone tone.
            Return only the cover letter body, no preamble or explanation.
        """.trimIndent()

        return repository.generateText(instruction)
    }
}