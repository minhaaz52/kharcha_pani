package com.example.kharchapani.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import com.example.kharchapani.data.models.Bill
import com.example.kharchapani.data.models.BillSplit
import com.example.kharchapani.data.models.User
import com.example.kharchapani.data.repository.BillRepository
import com.example.kharchapani.data.repository.UserRepository

class BillViewModel(
    private val billRepository: BillRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _bills = mutableStateOf<List<Bill>>(emptyList())
    val bills: State<List<Bill>> = _bills

    private val _selectedParticipants = mutableStateOf<List<User>>(emptyList())
    val selectedParticipants: State<List<User>> = _selectedParticipants

    private val _billSplits = mutableStateOf<List<BillSplit>>(emptyList())
    val billSplits: State<List<BillSplit>> = _billSplits

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    init {
        loadBills()
    }

    fun loadBills() {
        val currentUserId = userRepository.getCurrentUser()?.id ?: return
        _bills.value = billRepository.getBillsByUser(currentUserId)
    }

    fun createBill(title: String, amount: String, participants: List<User>): Boolean {
        return try {
            _isLoading.value = true

            if (title.trim().isEmpty()) {
                _errorMessage.value = "Bill title cannot be empty"
                _isLoading.value = false
                return false
            }

            if (participants.isEmpty()) {
                _errorMessage.value = "Select at least one participant"
                _isLoading.value = false
                return false
            }

            val amountValue = amount.toDoubleOrNull() ?: run {
                _errorMessage.value = "Invalid amount"
                _isLoading.value = false
                return false
            }

            if (amountValue <= 0) {
                _errorMessage.value = "Amount must be greater than 0"
                _isLoading.value = false
                return false
            }

            billRepository.createBill(
                title = title,
                amount = amountValue,
                participantIds = participants.map { it.id }
            )

            loadBills()
            clearSelectedParticipants()
            _errorMessage.value = null
            _isLoading.value = false
            true
        } catch (e: Exception) {
            _errorMessage.value = "Error creating bill: ${e.message}"
            _isLoading.value = false
            false
        }
    }

    fun addParticipant(user: User) {
        val current = _selectedParticipants.value.toMutableList()
        if (!current.any { it.id == user.id }) {
            current.add(user)
            _selectedParticipants.value = current
        }
    }

    fun removeParticipant(userId: String) {
        val current = _selectedParticipants.value.toMutableList()
        current.removeAll { it.id == userId }
        _selectedParticipants.value = current
    }

    fun clearSelectedParticipants() {
        _selectedParticipants.value = emptyList()
    }

    fun isParticipantSelected(userId: String): Boolean {
        return _selectedParticipants.value.any { it.id == userId }
    }

    fun calculateBillSplits(billId: String) {
        val bill = billRepository.getBillById(billId) ?: return
        _billSplits.value = billRepository.calculateSplits(bill)
    }

    fun getFormattedDate(timestamp: Long): String {
        return billRepository.getFormattedDate(timestamp)
    }

    fun clearError() {
        _errorMessage.value = null
    }
}

