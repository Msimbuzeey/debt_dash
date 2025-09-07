package com.example.joyride7.data

import com.example.joyride7.data.model.Transaction
import com.example.joyride7.data.model.TransactionsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class OfflineTransactionsRepository(
    private val transactionDao: TransactionDao,
    private val userDao: UserDao
) : TransactionsRepository {
    override fun getAllTransactionsStream(): Flow<List<Transaction>> {
        TODO("Not yet implemented")
    }

    override fun getAllTransactionsForUser(userId: Int): Flow<List<Transaction>> =
        transactionDao.getAllTransactionsFromUser(userId)

    override fun getTransactionStreamById(id: Int): Flow<Transaction?> {
        TODO("Not yet implemented")
    }

    override suspend fun insertTransaction(transaction: Transaction) {
        val user = userDao.getUserById(transaction.userId).first()
        val newBalance = user.balance.plus(transaction.amount)

        userDao.update(user.copy(balance = newBalance))
        transactionDao.insert(transaction)
    }

    override fun getTotalCredited(): Flow<Double> {
        return transactionDao.getTotalCredited()
    }

    override fun getTotalDebted(): Flow<Double> {
        return transactionDao.getTotalDebted()
    }

    override suspend fun deleteTransaction(transaction: Transaction) {
        TODO("Not yet implemented")
    }

    override suspend fun updateTransaction(transaction: Transaction) {
        TODO("Not yet implemented")
    }



}