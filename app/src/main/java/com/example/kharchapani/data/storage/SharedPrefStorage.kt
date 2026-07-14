package com.example.kharchapani.data.storage

import android.content.Context
import android.content.SharedPreferences
import com.example.kharchapani.data.models.Bill
import com.example.kharchapani.data.models.User
import org.json.JSONArray
import org.json.JSONObject

class SharedPrefStorage(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("kharchapani_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_CURRENT_USER_ID = "current_user_id"
        private const val KEY_USERS = "users"
        private const val KEY_BILLS = "bills"
    }

    // User operations
    fun saveUsers(users: List<User>) {
        val jsonArray = JSONArray()
        users.forEach { user ->
            val obj = JSONObject().apply {
                put("id", user.id)
                put("name", user.name)
                put("createdAt", user.createdAt)
            }
            jsonArray.put(obj)
        }
        prefs.edit().putString(KEY_USERS, jsonArray.toString()).apply()
    }

    fun getUsers(): List<User> {
        val json = prefs.getString(KEY_USERS, "[]") ?: "[]"
        return try {
            val jsonArray = JSONArray(json)
            val users = mutableListOf<User>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                users.add(
                    User(
                        id = obj.getString("id"),
                        name = obj.getString("name"),
                        createdAt = obj.getLong("createdAt")
                    )
                )
            }
            users
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun setCurrentUser(userId: String) {
        prefs.edit().putString(KEY_CURRENT_USER_ID, userId).apply()
    }

    fun getCurrentUserId(): String? {
        return prefs.getString(KEY_CURRENT_USER_ID, null)
    }

    // Bill operations
    fun saveBills(bills: List<Bill>) {
        val jsonArray = JSONArray()
        bills.forEach { bill ->
            val participantsArray = JSONArray()
            bill.participants.forEach { participantsArray.put(it) }

            val obj = JSONObject().apply {
                put("id", bill.id)
                put("title", bill.title)
                put("amount", bill.amount)
                put("createdBy", bill.createdBy)
                put("participants", participantsArray)
                put("createdAt", bill.createdAt)
            }
            jsonArray.put(obj)
        }
        prefs.edit().putString(KEY_BILLS, jsonArray.toString()).apply()
    }

    fun getBills(): List<Bill> {
        val json = prefs.getString(KEY_BILLS, "[]") ?: "[]"
        return try {
            val jsonArray = JSONArray(json)
            val bills = mutableListOf<Bill>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val participantsArray = obj.getJSONArray("participants")
                val participants = mutableListOf<String>()
                for (j in 0 until participantsArray.length()) {
                    participants.add(participantsArray.getString(j))
                }
                bills.add(
                    Bill(
                        id = obj.getString("id"),
                        title = obj.getString("title"),
                        amount = obj.getDouble("amount"),
                        createdBy = obj.getString("createdBy"),
                        participants = participants,
                        createdAt = obj.getLong("createdAt")
                    )
                )
            }
            bills
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun clear() {
        prefs.edit().clear().apply()
    }
}

