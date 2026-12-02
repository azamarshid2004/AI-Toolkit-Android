package com.azam.aiemailgenerator.data.model

import com.google.gson.annotations.SerializedName

data class ClaudeRequest(
    val model: String,

    @SerializedName("max_tokens")
    val maxTokens: Int,

    val messages: List<ClaudeMessage>
)

data class ClaudeMessage(
    val role: String,
    val content: String
)