package com.example.joyride7.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Composable
fun NewUserDialog(
    onSaveClicked: (String) -> Unit,
    toggleIsVisible: (Boolean) -> Unit
) {
    val (userNameText, onUserTextChanged) = rememberSaveable { mutableStateOf("") }
    Dialog(
        onDismissRequest = { toggleIsVisible(false) },
    ) {
        Card {
            Column(Modifier.padding(horizontal = 14.dp, vertical = 16.dp)) {
                OutlinedTextField(
                    value = userNameText,
                    onValueChange = onUserTextChanged,
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(text = "Enter New User Name")
                    },
                    shape = RoundedCornerShape(20.dp)
                )
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
                ) {
                    OutlinedButton(onClick = { toggleIsVisible(false) }) {
                        Text(text = "Cancel")
                    }
                    Button(onClick = { onSaveClicked.invoke(userNameText) }) {
                        Text(text = "Save")
                    }
                }
            }
        }
    }
}