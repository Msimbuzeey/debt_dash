package com.example.joyride7.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.joyride7.domain.model.AmountType
import com.example.joyride7.ui.theme.EverGreen

@Composable
fun AmountType.color(): Color {
    return when (this) {
        AmountType.DEBIT -> Color.Red
        AmountType.NONE -> MaterialTheme.colorScheme.onSurface
        AmountType.CREDIT -> EverGreen
    }
}
