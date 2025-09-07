package com.example.joyride7.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.joyride7.utils.CurrencyVisualTransformation

@Composable
fun NewTransactionDialog(
    onSaveClicked: (String, String) -> Unit,
    toggleIsVisible: (Boolean) -> Unit
) {
    var amountText by rememberSaveable { mutableStateOf("") }
    val (descriptionText, onDescriptionTextChanged) = rememberSaveable { mutableStateOf("") }
    Dialog(
        onDismissRequest = { toggleIsVisible(false) },
    ) {
        Card {
            Column(Modifier.padding(horizontal = 14.dp, vertical = 16.dp)) {
                OutlinedTextField(
                    value = amountText,
                    onValueChange = { input ->
                        /*if (input.isNotEmpty()) {
                            val digitsOnly = input.filter { it.isDigit() or (it == '.') }
                            println(digitsOnly)
                            amountText = formatCurrency(digitsOnly.toDouble())
                            println("Amt:$amountText")
                        }
                        else{
                            amountText = input
                        }*/
                        amountText = input
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(text = "Amount")
                    },
                    shape = RoundedCornerShape(20.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    visualTransformation = CurrencyVisualTransformation
                )
                OutlinedTextField(
                    value = descriptionText,
                    onValueChange = onDescriptionTextChanged,
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(text = "Description")
                    },
                    shape = RoundedCornerShape(20.dp),
                )
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
                ) {
                    OutlinedButton(onClick = { toggleIsVisible(false) }) {
                        Text(text = "Cancel")
                    }
                    Button(onClick = {
                        onSaveClicked.invoke(
                            amountText.filter { it.isDigit() or (it == '.') },
                            descriptionText
                        )
                    }) {
                        Text(text = "Save")
                    }
                }
            }
        }
    }
}