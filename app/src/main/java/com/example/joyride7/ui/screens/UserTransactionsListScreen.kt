package com.example.joyride7.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.joyride7.R
import com.example.joyride7.data.model.Transaction
import com.example.joyride7.domain.UserTransactionsViewModel
import com.example.joyride7.domain.model.TransactionDetails
import com.example.joyride7.ui.components.NewTransactionDialog
import com.example.joyride7.ui.components.TransactionItem
import com.example.joyride7.ui.components.TransactionInfoDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserTransactionsListScreen(
    modifier: Modifier = Modifier,
    userTransactionsViewModel: UserTransactionsViewModel,
    onNavigateBack: () -> Unit,
) {
    val uiState by userTransactionsViewModel.transactionsUiState.collectAsStateWithLifecycle()

    var selectedTransaction by remember { mutableStateOf<TransactionDetails?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = uiState.userName) },
                navigationIcon = {
                    IconButton(onClick = { onNavigateBack() }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Navigate Back"
                        )
                    }
                })
        },
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(onClick = { userTransactionsViewModel.toggleDialogVisibility(true) }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add A Transaction to this user"
                )
            }
        }
    ) { innerPadding ->
        TransactionsList(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            transactionsList = uiState.transactionsList,
            onTransactionsClick = {
                selectedTransaction = it
            }
        )
        if (userTransactionsViewModel.isNewUserDialogOpen) {
            NewTransactionDialog(
                onSaveClicked = { amount, description ->
                    userTransactionsViewModel.addTransaction(amount.toDouble(), description)
                },
                toggleIsVisible = { userTransactionsViewModel.toggleDialogVisibility(it) })
        }

        selectedTransaction?.let {
            TransactionInfoDialog(it) {
                selectedTransaction = null
            }
        }
    }
}


@Composable
fun TransactionsList(
    modifier: Modifier = Modifier,
    transactionsList: List<TransactionDetails>,
    onTransactionsClick: (TransactionDetails) -> Unit
) {
    if (transactionsList.isEmpty()) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Text(
                text = "No Transactions Yet For This User\nTap the Add Icon to Enter New Transaction",
                textAlign = TextAlign.Center
            )
        }
    } else {
        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(horizontal = 12.dp)
        ) {
            items(transactionsList) { transaction ->
                TransactionItem(transaction = transaction, onTransactionClick = {
                    onTransactionsClick(
                        transaction
                    )
                })
            }
        }
    }
}