package com.example.joyride7.di

import android.content.Context
import com.example.joyride7.data.OfflineTransactionsRepository
import com.example.joyride7.data.OfflineUsersRepository
import com.example.joyride7.data.TransactionsDatabase
import com.example.joyride7.data.model.TransactionsRepository
import com.example.joyride7.data.model.UsersRepository

/**
 * App container for Dependency injection.
 */
interface AppContainer {
    val usersRepository: UsersRepository
    val transactionsRepository: TransactionsRepository
}

/**
 * [AppContainer] implementation that provides instance of [UsersRepository]
 */
class AppDataContainer(private val context: Context) : AppContainer {
    /**
     * Implementation for [UsersRepository], remember the manual DI, instantiate the
     * repo passing in the singular Inventory database itemDAO
     */

    override val usersRepository: UsersRepository by lazy {
        OfflineUsersRepository(TransactionsDatabase.getDatabase(context).usersDao())
    }

    override val transactionsRepository: TransactionsRepository by lazy {
        OfflineTransactionsRepository(
            TransactionsDatabase.getDatabase(context).transactionDao(),
            TransactionsDatabase.getDatabase(context).usersDao()
        )
    }

    /*override val userPreferenceRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(dataStore = dataStore)
    }*/
}