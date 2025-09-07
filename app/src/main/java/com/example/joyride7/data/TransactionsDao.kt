package com.example.joyride7.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.joyride7.data.model.Transaction
import kotlinx.coroutines.flow.Flow

/**
 * DAOs help describe the methods to access the database, mapping SQL queries to kotlin code or functions to be exact**/
@Dao
interface TransactionDao {

    // for database transaction insertion, allows passing an onConflictStrategy param, usually used if multiple places in
    // project can insert. But since we have only 1 insert point, we can use ignore
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(transaction: Transaction)

    @Update
    suspend fun update(transaction: Transaction)

    @Delete
    suspend fun delete(transaction: Transaction)

    @Query("SELECT * FROM transactions WHERE userId=:userId ORDER BY dateTimeMade")
    fun getAllTransactionsFromUser(userId: Int): Flow<List<Transaction>>

    /**
     * Above are common implemented queries, below custom query calls
     * The :arg notation used to reference actual function arguments
     * We use Flow as they notify data updates, though Room already does this for you using that returned Flow*/
    @Query("SELECT * from transactions WHERE id = :id")
    fun getTransactionById(id: Int): Flow<Transaction>

    /**
     * Room automatically handles concurrent calling of these methods, so manual suspend not exactly necessary*/
    /*@Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<Transaction>>*/

    @Query("DELETE FROM transactions WHERE id=:id")
    suspend fun deleteTransactionById(id: Int)

    @Query("SELECT COALESCE(SUM(amount), 0) FROM transactions WHERE amount > 0")
    fun getTotalCredited(): Flow<Double>

    @Query("SELECT COALESCE(SUM(amount), 0) FROM transactions WHERE amount < 0")
    fun getTotalDebted(): Flow<Double>

    /*@Query("SELECT * FROM transactions WHERE id=:id")
    suspend fun getTransactionById(id: Int)*/

}