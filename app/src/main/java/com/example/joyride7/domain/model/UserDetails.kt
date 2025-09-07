package com.example.joyride7.domain.model

import com.example.joyride7.data.model.User
import com.example.joyride7.utils.formatCash

data class UserDetails(
    val id: Int = 0,
    val name: String,
    val balance: String,
    val balanceType: AmountType
)

fun User.toDetails(): UserDetails = UserDetails(
    id = id,
    name = name,
    balance = formatCash(balance),
    balanceType = AmountType.determine(balance)
)