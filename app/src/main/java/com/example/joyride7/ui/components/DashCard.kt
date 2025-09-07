package com.example.joyride7.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.joyride7.R
import com.example.joyride7.domain.model.AmountType
import com.example.joyride7.ui.color

@Composable
fun DashCard(
    modifier: Modifier = Modifier,
    value: String,
) {
    val amountType = remember(value) {
        AmountType.determine(value.filter { it != ',' }.toDouble())
    }
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors().copy(containerColor = amountType.color().copy(alpha = .15f)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            OutlineIcon(
                painter = painterResource(if (amountType == AmountType.DEBIT) R.drawable.ic_arrow_downward else R.drawable.ic_arrow_upward),
                fillColor = amountType.color(),
            )
            Text(text = "$value/=", color = amountType.color())
        }
        /*Column(
            modifier = Modifier.padding(vertical = 20.dp, horizontal = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(painterResource),
                contentDescription = null,
                Modifier.size(32.dp),
                tint = amountType.color()
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(text = type, style = MaterialTheme.typography.titleLarge, color = amountType.color())
            Text(text = "$value/=", color = amountType.color())
        }*/
    }
}