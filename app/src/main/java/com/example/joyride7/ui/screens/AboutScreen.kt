package com.example.joyride7.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("DebtDash", style = MaterialTheme.typography.headlineLarge)
        Text("Made by Eddie Stark\n©Copyrights 2025\nAll Rights Reserved")
    }
}