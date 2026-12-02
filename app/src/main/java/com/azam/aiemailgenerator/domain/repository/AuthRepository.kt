package com.azam.aiemailgenerator.domain.repository

interface AuthRepository {

    suspend fun signUp(email: String, password: String): String

    suspend fun login(email: String, password: String): String

    fun logout()

    fun getCurrentUserId(): String?

    fun getCurrentUserEmail(): String?

    fun getLastSignInTimestamp(): Long?

    suspend fun sendPasswordResetEmail(email: String)
}