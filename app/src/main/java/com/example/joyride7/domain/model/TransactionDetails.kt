package com.example.joyride7.domain.model

import com.example.joyride7.data.model.Transaction
import com.example.joyride7.utils.epochSecondsToDateFormat
import com.example.joyride7.utils.formatCash


data class TransactionDetails(
    val amount: String,
    val type: AmountType,
    val dateTimeMade: String,
    val dateTimeDue: String,
    val description: String?
)

fun Transaction.toDetails() : TransactionDetails = TransactionDetails(
    amount = formatCash(amount),
    type = AmountType.determine(amount),
    dateTimeMade = epochSecondsToDateFormat(dateTimeMade),
    dateTimeDue = epochSecondsToDateFormat(dateTimeDue),
    description = description?: "None",
)