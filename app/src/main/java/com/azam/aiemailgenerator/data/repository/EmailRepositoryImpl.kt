package com.azam.aiemailgenerator.data.repository

import com.azam.aiemailgenerator.data.model.ClaudeMessage
import com.azam.aiemailgenerator.data.model.ClaudeRequest
import com.azam.aiemailgenerator.data.remote.ClaudeApi
import com.azam.aiemailgenerator.domain.repository.EmailRepository

class EmailRepositoryImpl(
    private val api: ClaudeApi,
    private val apiKey: String
) : EmailRepository {

    override suspend fun generateEmail(
        prompt: String,
        tone: String
    ): String {

        val request = ClaudeRequest(
            model = "claude-haiku-4-5-20251001",
            maxTokens = 500,
            messages = listOf(
                ClaudeMessage(
                    role = "user",
                    content = """
                        Write a $tone email.

                        User Request:
                        $prompt
                    """.trimIndent()
                )
            )
        )

        val response = api.generateEmail(
            apiKey = apiKey,
            request = request
        )

        return response.content.first().text
    }
}