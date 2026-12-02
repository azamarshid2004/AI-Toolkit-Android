package com.azam.aiemailgenerator.domain.repository

import com.azam.aiemailgenerator.domain.model.EmailHistoryItem

interface HistoryRepository {

    suspend fun saveHistoryItem(userId: String, item: EmailHistoryItem)

    suspend fun getHistory(userId: String): List<EmailHistoryItem>
}