package com.example.joyride7.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int,
    val amount: Double,
    val dateTimeMade: Long,
    val dateTimeDue: Long,
    val description: String?
)
