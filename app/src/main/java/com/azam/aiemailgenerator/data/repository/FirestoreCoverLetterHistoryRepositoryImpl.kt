package com.azam.aiemailgenerator.data.repository

import com.azam.aiemailgenerator.domain.model.CoverLetterHistoryItem
import com.azam.aiemailgenerator.domain.repository.CoverLetterHistoryRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.Source
import kotlinx.coroutines.tasks.await

class FirestoreCoverLetterHistoryRepositoryImpl(
    private val firestore: FirebaseFirestore
) : CoverLetterHistoryRepository {

    override suspend fun saveHistoryItem(userId: String, item: CoverLetterHistoryItem) {
        val docRef = firestore
            .collection("users")
            .document(userId)
            .collection("coverLetterHistory")
            .document()

        val itemWithId = item.copy(id = docRef.id)

        docRef.set(itemWithId).await()
    }

    override suspend fun getHistory(userId: String): List<CoverLetterHistoryItem> {
        val snapshot = firestore
            .collection("users")
            .document(userId)
            .collection("coverLetterHistory")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .get(Source.SERVER)
            .await()

        return snapshot.toObjects(CoverLetterHistoryItem::class.java)
    }
}