package com.example.joyride7.di

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.joyride7.DebtDashApplication
import com.example.joyride7.MainViewModel
import com.example.joyride7.domain.UserTransactionsViewModel


object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            MainViewModel(
                debtDashApp().container.usersRepository,
                debtDashApp().container.transactionsRepository
            )
        }

        initializer {
            UserTransactionsViewModel(
                this.createSavedStateHandle(),
                debtDashApp().container.transactionsRepository
            )
        }

        /*initializer {
            AffirmationItemViewModel(
                this.createSavedStateHandle(),
                debtDashApp().container.affirmationsRepository
            )
        }

        initializer {
            AffirmationEditViewModel(
                this.createSavedStateHandle(),
                debtDashApp().container.affirmationsRepository
            )
        }*/

    }
}

/**
 * Extension function to queries for [Application] object and returns an instance of
 * [com.example.joyride7.DebtDashApplication].
 */
fun CreationExtras.debtDashApp(): DebtDashApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as DebtDashApplication)