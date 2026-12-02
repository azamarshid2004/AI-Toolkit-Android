package com.azam.aiemailgenerator.domain.repository

import com.azam.aiemailgenerator.domain.model.GrammarHistoryItem

interface GrammarHistoryRepository {

    suspend fun saveHistoryItem(userId: String, item: GrammarHistoryItem)

    suspend fun getHistory(userId: String): List<GrammarHistoryItem>
}