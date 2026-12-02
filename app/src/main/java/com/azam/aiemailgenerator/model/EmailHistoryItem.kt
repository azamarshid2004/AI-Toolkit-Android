package com.azam.aiemailgenerator.domain.model

data class EmailHistoryItem(
    val id: String = "",
    val prompt: String = "",
    val tone: String = "",
    val email: String = "",
    val timestamp: Long = System.currentTimeMillis()
)