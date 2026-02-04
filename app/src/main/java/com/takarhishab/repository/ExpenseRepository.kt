package com.takarhishab.repository

import com.takarhishab.data.Expense
import com.takarhishab.data.ExpenseDao
import kotlinx.coroutines.flow.Flow

// Repository keeps data access code away from the UI layer.
class ExpenseRepository(private val expenseDao: ExpenseDao) {
    val allExpenses: Flow<List<Expense>> = expenseDao.getAllExpenses()
    val totalExpense: Flow<Double?> = expenseDao.getTotalExpense()

    suspend fun insertExpense(expense: Expense) {
        expenseDao.insertExpense(expense)
    }

    suspend fun deleteExpense(expense: Expense) {
        expenseDao.deleteExpense(expense)
    }
}
