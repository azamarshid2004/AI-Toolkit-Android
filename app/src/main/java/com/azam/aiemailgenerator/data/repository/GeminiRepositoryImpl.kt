package com.azam.aiemailgenerator.data.repository

import com.azam.aiemailgenerator.data.model.Content
import com.azam.aiemailgenerator.data.model.GeminiRequest
import com.azam.aiemailgenerator.data.model.Part
import com.azam.aiemailgenerator.data.model.SystemInstruction
import com.azam.aiemailgenerator.data.remote.GeminiApi
import com.azam.aiemailgenerator.domain.repository.AiTextRepository
import com.azam.aiemailgenerator.domain.repository.EmailRepository

class GeminiRepositoryImpl(
    private val api: GeminiApi,
    private val apiKey: String
) : EmailRepository, AiTextRepository {

    private val modelName = "gemini-3.5-flash" // confirm current free-tier name in AI Studio

    override suspend fun generateEmail(
        prompt: String,
        tone: String
    ): String {
        return callGemini(
            userText = prompt,
            systemText = "Write the email in a $tone tone. Return only the email body, no preamble."
        )
    }

    override suspend fun generateText(instruction: String): String {
        return callGemini(
            userText = instruction,
            systemText = null
        )
    }

    private suspend fun callGemini(
        userText: String,
        systemText: String?
    ): String {

        val request = GeminiRequest(
            contents = listOf(
                Content(parts = listOf(Part(text = userText)))
            ),
            systemInstruction = systemText?.let {
                SystemInstruction(parts = listOf(Part(text = it)))
            }
        )

        val response = api.generateContent(
            model = modelName,
            apiKey = apiKey,
            request = request
        )

        return response.candidates
            ?.firstOrNull()
            ?.content
            ?.parts
            ?.firstOrNull()
            ?.text
            ?: throw Exception("Empty response from Gemini")
    }
}