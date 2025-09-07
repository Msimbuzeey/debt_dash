package com.example.joyride7.domain

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.joyride7.data.model.Transaction
import com.example.joyride7.data.model.TransactionsRepository
import com.example.joyride7.domain.model.TransactionDetails
import com.example.joyride7.domain.model.toDetails
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.ZonedDateTime

fun getDate(): Long {
    return ZonedDateTime.now().toEpochSecond()
}


class UserTransactionsViewModel(
    savedStateHandle: SavedStateHandle,
    private val transactionsRepository: TransactionsRepository
) : ViewModel() {
    var isNewUserDialogOpen by mutableStateOf(false)

    private val userId: Int = checkNotNull(savedStateHandle["userId"])

    var transactionsUiState: StateFlow<TransactionsListUiState> =
        transactionsRepository.getAllTransactionsForUser(userId).map {
            TransactionsListUiState(userName = "User X", transactionsList = it.map { it.toDetails() })
        }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = TransactionsListUiState(userName = "User X")
            )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }

    fun addTransaction(amount: Double, description:String) {
        viewModelScope.launch {
            transactionsRepository.insertTransaction(
                Transaction(
                    userId = userId,
                    amount = amount,
                    dateTimeMade = getDate(),
                    dateTimeDue = 0,
                    description = description
                )
            )
        }
        toggleDialogVisibility(false)
    }

    fun toggleDialogVisibility(mode: Boolean) {
        isNewUserDialogOpen = mode
    }
}

data class TransactionsListUiState(
    val userName: String,
    val transactionsList: List<TransactionDetails> = listOf(),
)