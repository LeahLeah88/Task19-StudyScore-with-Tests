package com.example.studyscore

import org.junit.Assert.assertEquals
import org.junit.Test

class ScoreCalculatorTest {
    @Test
    fun calculate_seventeenOfTwenty_returnsEightyFivePercentAndGradeFour() {
        // Arrange
        val total = 20
        val correct = 17

        // Act
        val result = ScoreCalculator.calculate(total, correct)

        // Assert
        assertEquals(ScoreResult(850, 4), result)
    }

    @Test
    fun calculate_fractionalPercentage_roundsToOneDecimal() {
        assertEquals(ScoreResult(667, 3), ScoreCalculator.calculate(3, 2))
    }

    @Test
    fun calculate_halfUpRounding_roundsToNextTenth() {
        assertEquals(ScoreResult(63, 2), ScoreCalculator.calculate(16, 1))
    }

    @Test
    fun calculate_allAndNoCorrectAnswers_returnsBoundaryScores() {
        assertEquals(ScoreResult(1000, 5), ScoreCalculator.calculate(10, 10))
        assertEquals(ScoreResult(0, 2), ScoreCalculator.calculate(10, 0))
    }

    @Test
    fun calculate_gradeThresholds_returnsExpectedGrades() {
        val expected = mapOf(499 to 2, 500 to 3, 749 to 3, 750 to 4, 899 to 4, 900 to 5)
        expected.forEach { (correct, grade) ->
            assertEquals("Correct answers: $correct", grade, ScoreCalculator.calculate(1000, correct).grade)
        }
    }

    @Test
    fun calculate_roundedPercentageDeterminesGrade() {
        assertEquals(ScoreResult(900, 5), ScoreCalculator.calculate(10000, 8995))
    }

    @Test(expected = IllegalArgumentException::class)
    fun calculate_invalidTotal_throwsException() {
        ScoreCalculator.calculate(0, 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun calculate_correctExceedsTotal_throwsException() {
        ScoreCalculator.calculate(5, 6)
    }
}
