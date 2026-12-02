package com.azam.aiemailgenerator.domain.model

data class CoverLetterHistoryItem(
    val id: String = "",
    val jobTitle: String = "",
    val companyName: String = "",
    val skills: String = "",
    val tone: String = "",
    val coverLetter: String = "",
    val timestamp: Long = System.currentTimeMillis()
)