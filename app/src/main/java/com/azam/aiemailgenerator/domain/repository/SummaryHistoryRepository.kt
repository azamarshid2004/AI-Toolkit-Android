package com.azam.aiemailgenerator.domain.repository

import com.azam.aiemailgenerator.domain.model.SummaryHistoryItem

interface SummaryHistoryRepository {

    suspend fun saveHistoryItem(userId: String, item: SummaryHistoryItem)

    suspend fun getHistory(userId: String): List<SummaryHistoryItem>
}