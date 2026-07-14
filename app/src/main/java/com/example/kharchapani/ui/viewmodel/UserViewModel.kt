package com.example.kharchapani.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import com.example.kharchapani.data.models.User
import com.example.kharchapani.data.repository.UserRepository

class UserViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _allUsers = mutableStateOf<List<User>>(emptyList())
    val allUsers: State<List<User>> = _allUsers

    private val _searchQuery = mutableStateOf("")
    val searchQuery: State<String> = _searchQuery

    private val _filteredUsers = mutableStateOf<List<User>>(emptyList())
    val filteredUsers: State<List<User>> = _filteredUsers

    init {
        loadUsers()
    }

    fun loadUsers() {
        _allUsers.value = userRepository.getAllUsers()
        updateFilteredUsers()
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        updateFilteredUsers()
    }

    private fun updateFilteredUsers() {
        val query = _searchQuery.value
        _filteredUsers.value = if (query.isEmpty()) {
            _allUsers.value
        } else {
            userRepository.searchUsers(query, excludeCurrentUser = true)
        }
    }

    fun clearSearch() {
        _searchQuery.value = ""
        updateFilteredUsers()
    }
}

