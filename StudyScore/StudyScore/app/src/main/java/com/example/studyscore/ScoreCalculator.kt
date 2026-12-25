package com.example.studyscore

/** Percentage in tenths of a percent; for example, 875 means 87.5%. */
data class ScoreResult(val percentTenths: Int, val grade: Int)

object ScoreCalculator {
    fun calculate(total: Int, correct: Int): ScoreResult {
        require(total in 1..InputValidator.MAX_TOTAL) { "Invalid number of questions" }
        require(correct in 0..total) { "Invalid number of correct answers" }

        // Integer arithmetic: round to the nearest tenth of a percent (half up).
        val percentTenths = (correct * 1_000 + total / 2) / total
        val grade = when {
            percentTenths >= 900 -> 5
            percentTenths >= 750 -> 4
            percentTenths >= 500 -> 3
            else -> 2
        }
        return ScoreResult(percentTenths, grade)
    }
}
