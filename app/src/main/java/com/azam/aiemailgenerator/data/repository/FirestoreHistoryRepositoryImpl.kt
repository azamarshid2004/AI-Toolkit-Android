package com.azam.aiemailgenerator.data.repository

import com.azam.aiemailgenerator.domain.model.EmailHistoryItem
import com.azam.aiemailgenerator.domain.repository.HistoryRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

class FirestoreHistoryRepositoryImpl(
    private val firestore: FirebaseFirestore
) : HistoryRepository {

    override suspend fun saveHistoryItem(userId: String, item: EmailHistoryItem) {
        val docRef = firestore
            .collection("users")
            .document(userId)
            .collection("history")
            .document()

        val itemWithId = item.copy(id = docRef.id)

        docRef.set(itemWithId).await()
    }

    override suspend fun getHistory(userId: String): List<EmailHistoryItem> {
        val snapshot = firestore
            .collection("users")
            .document(userId)
            .collection("history")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .get(com.google.firebase.firestore.Source.SERVER)
            .await()

        return snapshot.toObjects(EmailHistoryItem::class.java)
    }
}