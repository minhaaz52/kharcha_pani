package com.example.kharchapani.data.repository

import com.example.kharchapani.data.models.User
import com.example.kharchapani.data.storage.SharedPrefStorage
import java.util.UUID

class UserRepository(private val storage: SharedPrefStorage) {

    fun registerUser(name: String): User {
        val user = User(
            id = UUID.randomUUID().toString(),
            name = name.trim(),
            createdAt = System.currentTimeMillis()
        )
        val currentUsers = getAllUsers().toMutableList()
        currentUsers.add(user)
        storage.saveUsers(currentUsers)
        return user
    }

    fun getAllUsers(): List<User> {
        return storage.getUsers()
    }

    fun getCurrentUser(): User? {
        val currentUserId = storage.getCurrentUserId() ?: return null
        return getAllUsers().find { it.id == currentUserId }
    }

    fun setCurrentUser(userId: String) {
        storage.setCurrentUser(userId)
    }

    fun searchUsers(query: String, excludeCurrentUser: Boolean = true): List<User> {
        val allUsers = getAllUsers()
        val currentUserId = storage.getCurrentUserId()

        return allUsers.filter { user ->
            val matchesQuery = user.name.contains(query.trim(), ignoreCase = true)
            val isNotCurrentUser = !excludeCurrentUser || user.id != currentUserId
            matchesQuery && isNotCurrentUser
        }
    }

    fun getUserById(userId: String): User? {
        return getAllUsers().find { it.id == userId }
    }

    fun clearAllData() {
        storage.clear()
    }
}

