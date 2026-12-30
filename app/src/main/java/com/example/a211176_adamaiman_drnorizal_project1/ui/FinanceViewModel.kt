package com.example.a211176_adamaiman_drnorizal_project1.ui

import androidx.lifecycle.ViewModel
import com.example.a211176_adamaiman_drnorizal_project1.data.Gig
import com.example.a211176_adamaiman_drnorizal_project1.data.SampleData
import com.example.a211176_adamaiman_drnorizal_project1.data.Transaction
import com.example.a211176_adamaiman_drnorizal_project1.data.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class FinanceUiState(
    val transactions: List<Transaction> = emptyList(),
    val startingBalance: Double = 100.0,
    val monthlyBudget: Double = 500.0,
    val gigs: List<Gig> = SampleData.gigs,
    val selectedGig: Gig? = null,
    val editingTransaction: Transaction? = null,
    val pendingAmount: String = "",
    val pendingDestination: String = "",
    val requestedGigIds: Set<Int> = emptySet(),
    val completedGigIds: Set<Int> = emptySet()
) {
    val totalIncome: Double
        get() = transactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }

    val totalExpense: Double
        get() = transactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }

    val balance: Double get() = startingBalance + totalIncome - totalExpense

    val myGigs: List<Gig>
        get() = gigs.filter { it.id in requestedGigIds && it.id !in completedGigIds }

    val availableGigs: List<Gig>
        get() = gigs.filter { it.id !in requestedGigIds && it.id !in completedGigIds }
}

class FinanceViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FinanceUiState())
    val uiState: StateFlow<FinanceUiState> = _uiState.asStateFlow()

    private var nextId = 1

    private fun today(): String =
        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

    fun addTransaction(type: TransactionType, category: String, amount: Double, note: String) {
        val new = Transaction(nextId++, type, category, amount, today(), note)
        _uiState.update { it.copy(transactions = listOf(new) + it.transactions) }
    }

    fun selectGig(gig: Gig) {
        _uiState.update { it.copy(selectedGig = gig) }
    }

    fun addGigIncome(gig: Gig) {
        addTransaction(TransactionType.INCOME, "Gig", gig.pay, gig.title)
    }

    fun setPendingTransfer(amount: Double, destination: String) {
        _uiState.update {
            it.copy(pendingAmount = "%.2f".format(amount), pendingDestination = destination)
        }
    }

    fun clearPendingTransfer() {
        _uiState.update { it.copy(pendingAmount = "", pendingDestination = "") }
    }

    fun requestGig(gig: Gig) {
        _uiState.update { it.copy(requestedGigIds = it.requestedGigIds + gig.id) }
    }

    fun completeGig(gig: Gig) {
        addGigIncome(gig)
        _uiState.update {
            it.copy(
                requestedGigIds = it.requestedGigIds - gig.id,
                completedGigIds = it.completedGigIds + gig.id
            )
        }
    }
}