package com.example.joyride7.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.joyride7.R
import com.example.joyride7.domain.model.UserDetails
import com.example.joyride7.ui.color

@Composable
fun UserCard(
    modifier: Modifier = Modifier,
    user: UserDetails,
    dateDue: String,
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_outline_person_outline),
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )
                Column {
                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = dateDue,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Light)
                    )
                }
            }
            Text(
                text = "TSh.${user.balance}",
                color = user.balanceType.color()
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_keyboard_arrow_right),
                contentDescription = null
            )
        }
    }
}