package com.example.joyride7.domain.model

enum class AmountType {
    DEBIT,
    NONE,
    CREDIT;

    companion object {
        fun determine(amount: Double): AmountType =
            if (amount > 0) CREDIT else if (amount < 0) DEBIT else NONE
    }
}