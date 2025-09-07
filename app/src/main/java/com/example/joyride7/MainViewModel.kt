package com.example.joyride7

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.joyride7.data.model.TransactionsRepository
import com.example.joyride7.data.model.User
import com.example.joyride7.data.model.UsersRepository
import com.example.joyride7.domain.model.UserDetails
import com.example.joyride7.domain.model.toDetails
import com.example.joyride7.utils.formatCash
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val usersRepository: UsersRepository,
    transactionsRepository: TransactionsRepository
) : ViewModel() {

    var isNewUserDialogOpen by mutableStateOf(false)

    /**
     * Holds home ui state. The list of items are retrieved from [UsersRepository] and mapped to
     * [HomeUiState]
     */
    private val userListFlow = usersRepository.getAllUsersStream()
    private val totalCreditedFlow = transactionsRepository.getTotalCredited()
    private val totalDebtedFlow = transactionsRepository.getTotalDebted()

    val homeUiState: StateFlow<HomeUiState> =
        combine(userListFlow, totalCreditedFlow, totalDebtedFlow) { users, credited, debted ->
            HomeUiState(
                userList = users.map { it.toDetails() },
                isNewUserDialogOpen = isNewUserDialogOpen,
                totalCredited = formatCash(credited),
                totalDebted = formatCash(debted)
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = HomeUiState()
        )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }

    fun toggleDialogVisibility(mode: Boolean) {
        isNewUserDialogOpen = mode
    }

    fun saveNewUser(name: String) {
        viewModelScope.launch {
            usersRepository.insertUser(User(name = name))
        }
    }

    fun deleteUser(id: Int) {
        viewModelScope.launch {
            usersRepository.deleteUserById(id)
        }
    }
}

/**
 * Ui State for HomeScreen
 */
data class HomeUiState(
    val userList: List<UserDetails> = listOf(),
    var isNewUserDialogOpen: Boolean = false,
    val totalCredited: String = "0",
    val totalDebted: String = "0"
)