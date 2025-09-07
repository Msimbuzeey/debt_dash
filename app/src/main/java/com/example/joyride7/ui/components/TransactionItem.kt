package com.example.joyride7.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.joyride7.R
import com.example.joyride7.domain.model.AmountType
import com.example.joyride7.domain.model.TransactionDetails
import com.example.joyride7.ui.color

@Composable
fun TransactionItem(
    modifier: Modifier = Modifier,
    transaction: TransactionDetails,
    onTransactionClick: () -> Unit
) {
    OutlinedCard(
        onClick = {
            onTransactionClick()
        },
        modifier = modifier,
        border = BorderStroke(
            width = 1.dp,
            color = transaction.type.color()
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            OutlineIcon(
                painter = painterResource(if (transaction.type == AmountType.DEBIT) R.drawable.ic_arrow_downward else R.drawable.ic_arrow_upward),
                fillColor = transaction.type.color()
            )
            Text(text = "TSh.${transaction.amount}"/* style = MaterialTheme.typography.bodyMedium*/)
        }
    }
}