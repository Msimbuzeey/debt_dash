package com.example.joyride7.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.joyride7.data.model.User
import kotlinx.coroutines.flow.Flow

/**
 * DAOs help describe the methods to access the database, mapping SQL queries to kotlin code or functions to be exact**/
@Dao
interface UserDao {

    // for database user insertion, allows passing an onConflictStrategy param, usually used if multiple places in
    // project can insert. But since we have only 1 insert point, we can use ignore
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User)

    @Update
    suspend fun update(user: User)

    @Delete
    suspend fun delete(user: User)

    /**
     * Above are common implemented queries, below custom query calls
     * The :arg notation used to reference actual function arguments
     * We use Flow as they notify data updates, though Room already does this for you using that returned Flow*/
    @Query("SELECT * from users WHERE id = :id")
    fun getUserById(id: Int): Flow<User>

    /**
     * Room automatically handles concurrent calling of these methods, so manual suspend not exactly necessary*/
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Query("DELETE FROM users WHERE id=:id")
    suspend fun deleteUserById(id: Int)

    /*@Query("SELECT * FROM users WHERE id=:id")
    suspend fun getUserById(id: Int)*/

}