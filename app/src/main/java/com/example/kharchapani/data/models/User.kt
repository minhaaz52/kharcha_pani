package com.example.kharchapani.data.models

data class User(
    val id: String,
    val name: String,
    val createdAt: Long = System.currentTimeMillis()
)

