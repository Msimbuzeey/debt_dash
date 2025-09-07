package com.example.joyride7.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.joyride7.data.model.Transaction
import com.example.joyride7.data.model.User

/**
 * Database annotation requires several arguments to generate the implementations
 * Change the version number every time one updates the schema, exportSchema to false to not keep
 * schema version history*/
@Database(
    entities = [Transaction::class, User::class], version = 1, exportSchema = false,
    /*autoMigrations = [
           AutoMigration(from = 1, to = 2)
       ]*/
)
abstract class TransactionsDatabase : RoomDatabase() {

    // this returns the DAO so that the database knows about it
    abstract fun transactionDao(): TransactionDao
    abstract fun usersDao(): UserDao

    // allows external access to database and methods
    companion object {
        /**
         * The actual database instance, helps keeps a reference to it, ensuring
         * maintaining only a single instance of db which is an expensive init
         *
         * Volatile annotation means it will never be cached, and all reads and writes are to fro the main memory
         * Updates made to the variable in 1 thread are made visible to other threads, in this case makes
         * instance always up to date and same for all executions threads*/
        @Volatile
        private var Instance: TransactionsDatabase? = null

        /**
         * Multiple threads can request for a database instance at the same time(race condition)resulting in
         * two databases. [synchronized] block wrap, means that only 1 thread at a time can enter this block, which makes 1 db init
         *
         * Thus here, return db instance if not null or if null, create it using [Room.databaseBuilder] inside a [synchronized]*/
        fun getDatabase(context: Context): TransactionsDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    TransactionsDatabase::class.java,
                    "balance_book_database"
                )
//                    .createFromAsset("initial_debug_transactions.db")
                    .build().also { Instance = it }
            }
        }

        /**
         * Migration - When the schema changes*/
    }

}