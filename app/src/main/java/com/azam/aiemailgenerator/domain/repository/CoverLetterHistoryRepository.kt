package com.azam.aiemailgenerator.domain.repository

import com.azam.aiemailgenerator.domain.model.CoverLetterHistoryItem

interface CoverLetterHistoryRepository {

    suspend fun saveHistoryItem(userId: String, item: CoverLetterHistoryItem)

    suspend fun getHistory(userId: String): List<CoverLetterHistoryItem>
}