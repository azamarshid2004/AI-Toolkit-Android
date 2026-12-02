package com.azam.aiemailgenerator.data.remote

import com.azam.aiemailgenerator.data.model.ClaudeRequest
import com.azam.aiemailgenerator.data.model.ClaudeResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface ClaudeApi {

    @POST("v1/messages")
    suspend fun generateEmail(

        @Header("x-api-key")
        apiKey: String,

        @Header("anthropic-version")
        anthropicVersion: String = "2023-06-01",

        @Body
        request: ClaudeRequest

    ): ClaudeResponse
}