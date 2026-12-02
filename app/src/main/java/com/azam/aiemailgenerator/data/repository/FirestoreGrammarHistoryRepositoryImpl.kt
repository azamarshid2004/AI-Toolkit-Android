package com.azam.aiemailgenerator.data.repository

import com.azam.aiemailgenerator.domain.model.GrammarHistoryItem
import com.azam.aiemailgenerator.domain.repository.GrammarHistoryRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.Source
import kotlinx.coroutines.tasks.await

class FirestoreGrammarHistoryRepositoryImpl(
    private val firestore: FirebaseFirestore
) : GrammarHistoryRepository {

    override suspend fun saveHistoryItem(userId: String, item: GrammarHistoryItem) {
        val docRef = firestore
            .collection("users")
            .document(userId)
            .collection("grammarHistory")
            .document()

        val itemWithId = item.copy(id = docRef.id)

        docRef.set(itemWithId).await()
    }

    override suspend fun getHistory(userId: String): List<GrammarHistoryItem> {
        val snapshot = firestore
            .collection("users")
            .document(userId)
            .collection("grammarHistory")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .get(Source.SERVER)
            .await()

        return snapshot.toObjects(GrammarHistoryItem::class.java)
    }
}