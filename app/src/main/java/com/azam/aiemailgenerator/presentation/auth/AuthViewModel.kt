package com.azam.aiemailgenerator.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azam.aiemailgenerator.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<AuthUiState>(AuthUiState.Idle)

    val uiState: StateFlow<AuthUiState> =
        _uiState.asStateFlow()

    private val _resetPasswordState =
        MutableStateFlow<ResetPasswordState>(ResetPasswordState.Idle)

    val resetPasswordState: StateFlow<ResetPasswordState> =
        _resetPasswordState.asStateFlow()

    fun signUp(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading

            try {
                val userId = authRepository.signUp(email, password)
                _uiState.value = AuthUiState.Success(userId)
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Sign up failed")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading

            try {
                val userId = authRepository.login(email, password)
                _uiState.value = AuthUiState.Success(userId)
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Login failed")
            }
        }
    }

    fun sendPasswordResetEmail(email: String) {
        viewModelScope.launch {
            _resetPasswordState.value = ResetPasswordState.Loading

            try {
                authRepository.sendPasswordResetEmail(email)
                _resetPasswordState.value = ResetPasswordState.Success
            } catch (e: Exception) {
                _resetPasswordState.value =
                    ResetPasswordState.Error(e.message ?: "Failed to send reset email")
            }
        }
    }

    fun resetPasswordDialogDismissed() {
        _resetPasswordState.value = ResetPasswordState.Idle
    }

    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}

sealed interface ResetPasswordState {
    data object Idle : ResetPasswordState
    data object Loading : ResetPasswordState
    data object Success : ResetPasswordState
    data class Error(val message: String) : ResetPasswordState
}