package com.example.a211176_adamaiman_drnorizal_project1.data

enum class TransactionType { INCOME, EXPENSE }

data class Transaction(
    val id: Int,
    val type: TransactionType,
    val category: String,
    val amount: Double,
    val date: String,
    val note: String = ""
)

data class Gig(
    val id: Int,
    val title: String,
    val location: String,
    val distance: String,
    val pay: Double,
    val hours: String,
    val description: String,
    val flexible: Boolean = true
)