package com.example.joyride7.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.joyride7.domain.model.AmountType
import com.example.joyride7.domain.model.TransactionDetails

@Composable
fun TransactionInfoDialog(
    transaction: TransactionDetails,
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = modifier) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 16.dp)) {
                Text(
                    text = "Transaction Info",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold
                )
                InfoEntry(
                    key = "Amount",
                    value = transaction.amount,
                    modifier = Modifier.fillMaxWidth()
                )
                InfoEntry(
                    key = "Type",
                    value = when (transaction.type) {
                        AmountType.DEBIT -> "Debt"
                        AmountType.CREDIT
                            -> "Credit"

                        else -> {
                            "Invalid"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                InfoEntry(
                    key = "Description",
                    value = transaction.description ?: "None",
                    modifier = Modifier.fillMaxWidth()
                )
                InfoEntry(
                    key = "Date Made",
                    value = transaction.dateTimeMade,
                    modifier = Modifier.fillMaxWidth()
                )
                InfoEntry(
                    key = "Date Due",
                    value = transaction.dateTimeDue,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}


@Composable
fun InfoEntry(key: String, value: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .drawBehind {
                drawLine(
                    color = Color.Gray,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                )
            }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = key, modifier = Modifier.weight(.65f))
        Text(text = value, textAlign = TextAlign.Left, modifier = Modifier.weight(.6f))
    }
}