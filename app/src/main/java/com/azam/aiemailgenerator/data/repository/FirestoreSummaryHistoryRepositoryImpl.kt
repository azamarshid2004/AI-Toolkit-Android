package com.azam.aiemailgenerator.data.repository

import com.azam.aiemailgenerator.domain.model.SummaryHistoryItem
import com.azam.aiemailgenerator.domain.repository.SummaryHistoryRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.Source
import kotlinx.coroutines.tasks.await

class FirestoreSummaryHistoryRepositoryImpl(
    private val firestore: FirebaseFirestore
) : SummaryHistoryRepository {

    override suspend fun saveHistoryItem(userId: String, item: SummaryHistoryItem) {
        val docRef = firestore
            .collection("users")
            .document(userId)
            .collection("summaryHistory")
            .document()

        val itemWithId = item.copy(id = docRef.id)

        docRef.set(itemWithId).await()
    }

    override suspend fun getHistory(userId: String): List<SummaryHistoryItem> {
        val snapshot = firestore
            .collection("users")
            .document(userId)
            .collection("summaryHistory")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .get(Source.SERVER)
            .await()

        return snapshot.toObjects(SummaryHistoryItem::class.java)
    }
}