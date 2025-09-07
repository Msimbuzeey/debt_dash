package com.example.joyride7.utils

import android.icu.text.NumberFormat
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import java.util.Locale
import kotlin.text.iterator

object CurrencyVisualTransformation : VisualTransformation {

    override fun filter(text: AnnotatedString): TransformedText {
        val raw = text.text

        // Allow digits, dot, minus (minus only at start, dot only once)
        val cleaned = buildString {
            for ((i, ch) in raw.withIndex()) {
                when {
                    ch.isDigit() -> append(ch)
                    ch == '.' && !contains('.') -> append(ch)
                    ch == '-' && i == 0 -> append(ch)
                }
            }
        }

        // Format number with commas
        val formatted = cleaned.toDoubleOrNull()?.let {
            NumberFormat.getNumberInstance(Locale.US).format(it)
        } ?: cleaned

        // Offset mapping: original <-> transformed
        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                var transformedIndex = 0
                var digitsSeen = 0

                for (ch in formatted) {
                    if (ch.isDigit()) {
                        if (digitsSeen == offset) break
                        digitsSeen++
                    }
                    transformedIndex++
                }
                return transformedIndex
            }

            override fun transformedToOriginal(offset: Int): Int {
                var originalIndex = 0
                var digitsSeen = 0

                for ((i, ch) in formatted.withIndex()) {
                    if (i == offset) break
                    if (ch.isDigit()) digitsSeen++
                    originalIndex = digitsSeen
                }
                return originalIndex
            }
        }

        return TransformedText(androidx.compose.ui.text.AnnotatedString(formatted), offsetMapping)
    }
}