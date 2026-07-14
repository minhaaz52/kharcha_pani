package com.example.kharchapani.data.repository

import com.example.kharchapani.data.models.Bill
import com.example.kharchapani.data.models.BillSplit
import com.example.kharchapani.data.storage.SharedPrefStorage
import java.util.UUID

class BillRepository(
    private val storage: SharedPrefStorage,
    private val userRepository: UserRepository
) {

    fun createBill(title: String, amount: Double, participantIds: List<String>): Bill {
        val currentUserId = storage.getCurrentUserId() ?: throw IllegalStateException("No current user")
        
        val bill = Bill(
            id = UUID.randomUUID().toString(),
            title = title.trim(),
            amount = amount,
            createdBy = currentUserId,
            participants = (participantIds + currentUserId).distinct(),
            createdAt = System.currentTimeMillis()
        )

        val currentBills = getAllBills().toMutableList()
        currentBills.add(bill)
        storage.saveBills(currentBills)
        return bill
    }

    fun getAllBills(): List<Bill> {
        return storage.getBills()
    }

    fun getBillsByUser(userId: String): List<Bill> {
        return getAllBills().filter { bill ->
            bill.createdBy == userId || bill.participants.contains(userId)
        }
    }

    fun getBillById(billId: String): Bill? {
        return getAllBills().find { it.id == billId }
    }

    fun calculateSplits(bill: Bill): List<BillSplit> {
        val splitAmount = bill.amount / bill.participants.size

        return bill.participants.mapNotNull { userId ->
            val user = userRepository.getUserById(userId)
            if (user != null) {
                BillSplit(
                    userId = userId,
                    userName = user.name,
                    amount = splitAmount
                )
            } else {
                null
            }
        }
    }

    fun getFormattedDate(timestamp: Long): String {
        val currentTime = System.currentTimeMillis()
        val diffInSeconds = (currentTime - timestamp) / 1000

        return when {
            diffInSeconds < 60 -> "just now"
            diffInSeconds < 3600 -> "${diffInSeconds / 60} min ago"
            diffInSeconds < 86400 -> "${diffInSeconds / 3600} hours ago"
            diffInSeconds < 604800 -> "${diffInSeconds / 86400} days ago"
            else -> {
                val dateFormat = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
                dateFormat.format(timestamp)
            }
        }
    }

    fun clearAllData() {
        storage.clear()
    }
}

