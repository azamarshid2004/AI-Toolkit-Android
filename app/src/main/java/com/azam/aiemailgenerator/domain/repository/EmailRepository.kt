package com.azam.aiemailgenerator.domain.repository

interface EmailRepository {

    suspend fun generateEmail(
        prompt: String,
        tone: String
    ): String
}