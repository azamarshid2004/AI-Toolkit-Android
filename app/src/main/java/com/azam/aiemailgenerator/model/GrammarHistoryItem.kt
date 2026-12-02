package com.azam.aiemailgenerator.domain.model

data class GrammarHistoryItem(
    val id: String = "",
    val originalText: String = "",
    val correctedText: String = "",
    val timestamp: Long = System.currentTimeMillis()
)