package com.example.kharchapani.data.models

data class AppState(
    val currentUser: User? = null,
    val allUsers: List<User> = emptyList(),
    val bills: List<Bill> = emptyList()
)

