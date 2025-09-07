package com.example.joyride7.utils

import android.icu.text.NumberFormat
import android.icu.util.Currency
import android.icu.util.ULocale
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.time.ExperimentalTime

fun formatCash(number: Double): String {
    val formatter = NumberFormat.getNumberInstance() // Uses default locale
    formatter.currency = Currency.getInstance(ULocale.US)
    return formatter.format(number)
}

const val DATE_TIME_FORMAT = "EEEE, dd MMM yyyy, HH:mm:ss"

@OptIn(ExperimentalTime::class)
fun epochSecondsToDateFormat(dateTimeEpochSeconds: Long): String {
    return DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)
        .format(Instant.ofEpochSecond(dateTimeEpochSeconds).atZone(ZoneId.systemDefault()))
}