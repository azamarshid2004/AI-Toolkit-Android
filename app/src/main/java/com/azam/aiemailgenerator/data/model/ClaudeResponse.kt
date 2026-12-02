package com.azam.aiemailgenerator.data.model

data class ClaudeResponse(
    val id: String,
    val type: String,
    val role: String,
    val content: List<ClaudeContent>
)

data class ClaudeContent(
    val type: String,
    val text: String
)