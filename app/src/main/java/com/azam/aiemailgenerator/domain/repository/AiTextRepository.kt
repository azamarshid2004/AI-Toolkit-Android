package com.azam.aiemailgenerator.domain.repository

interface AiTextRepository {

    suspend fun generateText(instruction: String): String
}