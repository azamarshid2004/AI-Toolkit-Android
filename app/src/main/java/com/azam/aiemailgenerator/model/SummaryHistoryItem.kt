package com.azam.aiemailgenerator.domain.model

data class SummaryHistoryItem(
    val id: String = "",
    val originalText: String = "",
    val summary: String = "",
    val timestamp: Long = System.currentTimeMillis()
)