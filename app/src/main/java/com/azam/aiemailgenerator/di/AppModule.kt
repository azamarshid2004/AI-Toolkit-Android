package com.azam.aiemailgenerator.di

import com.azam.aiemailgenerator.BuildConfig.GEMINI_API_KEY
import com.azam.aiemailgenerator.data.remote.RetrofitInstance
import com.azam.aiemailgenerator.data.repository.FirebaseAuthRepositoryImpl
import com.azam.aiemailgenerator.data.repository.FirestoreCoverLetterHistoryRepositoryImpl
import com.azam.aiemailgenerator.data.repository.FirestoreGrammarHistoryRepositoryImpl
import com.azam.aiemailgenerator.data.repository.FirestoreHistoryRepositoryImpl
import com.azam.aiemailgenerator.data.repository.FirestoreSummaryHistoryRepositoryImpl
import com.azam.aiemailgenerator.data.repository.GeminiRepositoryImpl
import com.azam.aiemailgenerator.domain.repository.AiTextRepository
import com.azam.aiemailgenerator.domain.repository.AuthRepository
import com.azam.aiemailgenerator.domain.repository.CoverLetterHistoryRepository
import com.azam.aiemailgenerator.domain.repository.EmailRepository
import com.azam.aiemailgenerator.domain.repository.GrammarHistoryRepository
import com.azam.aiemailgenerator.domain.repository.HistoryRepository
import com.azam.aiemailgenerator.domain.repository.SummaryHistoryRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

object AppModule {

    private val geminiRepository: GeminiRepositoryImpl by lazy {
        GeminiRepositoryImpl(
            api = RetrofitInstance.geminiApi,
            apiKey = GEMINI_API_KEY
        )
    }

    val emailRepository: EmailRepository by lazy {
        geminiRepository
    }

    val aiTextRepository: AiTextRepository by lazy {
        geminiRepository
    }

    val authRepository: AuthRepository by lazy {
        FirebaseAuthRepositoryImpl(
            firebaseAuth = FirebaseAuth.getInstance()
        )
    }

    val historyRepository: HistoryRepository by lazy {
        FirestoreHistoryRepositoryImpl(
            firestore = FirebaseFirestore.getInstance()
        )
    }

    val coverLetterHistoryRepository: CoverLetterHistoryRepository by lazy {
        FirestoreCoverLetterHistoryRepositoryImpl(
            firestore = FirebaseFirestore.getInstance()
        )
    }

    val grammarHistoryRepository: GrammarHistoryRepository by lazy {
        FirestoreGrammarHistoryRepositoryImpl(
            firestore = FirebaseFirestore.getInstance()
        )
    }

    val summaryHistoryRepository: SummaryHistoryRepository by lazy {
        FirestoreSummaryHistoryRepositoryImpl(
            firestore = FirebaseFirestore.getInstance()
        )
    }
}