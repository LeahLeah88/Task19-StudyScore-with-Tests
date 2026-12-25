package com.example.studyscore

import java.util.Locale

object ScoreFormatter {
    fun formatPercent(percentTenths: Int): String {
        require(percentTenths in 0..1_000)
        return String.format(Locale.US, "%d.%d%%", percentTenths / 10, percentTenths % 10)
    }
}
