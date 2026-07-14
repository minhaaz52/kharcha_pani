package com.example.kharchapani.data.models

data class Bill(
    val id: String,
    val title: String,
    val amount: Double,
    val createdBy: String,
    val participants: List<String> = emptyList(), // List of user IDs
    val createdAt: Long = System.currentTimeMillis()
)

data class BillSplit(
    val userId: String,
    val userName: String,
    val amount: Double
)

