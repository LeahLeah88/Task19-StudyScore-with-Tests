package com.example.studyscore

import org.junit.Assert.assertEquals
import org.junit.Test

class ScoreFormatterTest {
    @Test
    fun formatPercent_wholeValue_keepsOneDecimal() {
        assertEquals("85.0%", ScoreFormatter.formatPercent(850))
    }

    @Test
    fun formatPercent_fractionalValue_showsDotAndPercentSign() {
        assertEquals("66.7%", ScoreFormatter.formatPercent(667))
    }

    @Test
    fun formatPercent_boundaryValues_showsZeroAndHundred() {
        assertEquals("0.0%", ScoreFormatter.formatPercent(0))
        assertEquals("100.0%", ScoreFormatter.formatPercent(1000))
    }
}
