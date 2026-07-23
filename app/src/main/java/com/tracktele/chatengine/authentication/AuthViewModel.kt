package com.tracktele.chatengine.authentication

import androidx.lifecycle.ViewModel
import com.tracktele.chatengine.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _state = MutableStateFlow<AuthState>(AuthState.Success)
    val state = _state.asStateFlow()

    fun register(name: String, email: String, password: String) {
        _state.value = AuthState.Loading
        repository.register(name, email, password) { success, error ->
            if (success) {
                _state.value = AuthState.Success
            } else {
                _state.value = AuthState.Error(error ?: "Erreur inconnue")
            }
        }
    }

    fun login(email: String, password: String) {
        _state.value = AuthState.Loading
        repository.login(email, password) { success, error ->
            if (success) {
                _state.value = AuthState.Success
            } else {
                _state.value = AuthState.Error(error ?: "Erreur")
            }
        }
    }

    fun logout() {
        repository.logout()
    }
}
