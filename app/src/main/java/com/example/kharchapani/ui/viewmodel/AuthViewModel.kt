package com.example.kharchapani.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import com.example.kharchapani.data.models.User
import com.example.kharchapani.data.repository.UserRepository

class AuthViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _currentUser = mutableStateOf<User?>(null)
    val currentUser: State<User?> = _currentUser

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    init {
        loadCurrentUser()
    }

    fun loadCurrentUser() {
        _currentUser.value = userRepository.getCurrentUser()
    }

    fun signUp(name: String): Boolean {
        return try {
            if (name.trim().isEmpty()) {
                _errorMessage.value = "Name cannot be empty"
                return false
            }

            if (name.length < 2) {
                _errorMessage.value = "Name must be at least 2 characters"
                return false
            }

            _isLoading.value = true
            val user = userRepository.registerUser(name)
            userRepository.setCurrentUser(user.id)
            _currentUser.value = user
            _errorMessage.value = null
            _isLoading.value = false
            true
        } catch (e: Exception) {
            _errorMessage.value = "Error: ${e.message}"
            _isLoading.value = false
            false
        }
    }

    fun logout() {
        userRepository.setCurrentUser("")
        _currentUser.value = null
        _errorMessage.value = null
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun isSignedIn(): Boolean {
        return _currentUser.value != null
    }
}

