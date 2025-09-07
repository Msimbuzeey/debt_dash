package com.example.joyride7.data.model

import kotlinx.coroutines.flow.Flow

interface TransactionsRepository {
    /**
     * Retrieve all the transactions from the the given data source.
     */
    fun getAllTransactionsStream(): Flow<List<Transaction>>

    fun getAllTransactionsForUser(userId: Int): Flow<List<Transaction>>

    /**
     * Retrieve an transaction from the given data source that matches with the [id].
     */
    fun getTransactionStreamById(id: Int): Flow<Transaction?>


    /**
     * Insert transaction in the data source
     */
    suspend fun insertTransaction(transaction: Transaction)

    /**
     * Delete transaction from the data source
     */
    suspend fun deleteTransaction(transaction: Transaction)

    /**
     * Update transaction in the data source
     */
    suspend fun updateTransaction(transaction: Transaction)

    fun getTotalCredited(): Flow<Double>

    fun getTotalDebted(): Flow<Double>

//    suspend fun deleteTransactionById(id: Int)

//    suspend fun getTransactionById(id: Int): Transaction
}