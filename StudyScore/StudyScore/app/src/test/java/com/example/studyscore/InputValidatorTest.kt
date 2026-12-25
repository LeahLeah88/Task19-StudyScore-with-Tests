package com.example.studyscore

import org.junit.Assert.assertEquals
import org.junit.Test

class InputValidatorTest {
    @Test
    fun validate_validInput_returnsNumbers() {
        // Arrange
        val total = " 20 "
        val correct = "17"

        // Act
        val result = InputValidator.validate(total, correct)

        // Assert
        assertEquals(ValidationResult.Success(20, 17), result)
    }

    @Test
    fun validate_emptyTotal_returnsEmptyTotalError() {
        assertEquals(
            ValidationResult.Failure(InputError.EMPTY_TOTAL),
            InputValidator.validate(" ", "5")
        )
    }

    @Test
    fun validate_zeroOrTooLargeTotal_returnsInvalidTotalError() {
        listOf("0", "-1", "10001", "2147483648", "a", "1.5").forEach { total ->
            assertEquals(
                "Invalid total: $total",
                ValidationResult.Failure(InputError.INVALID_TOTAL),
                InputValidator.validate(total, "0")
            )
        }
    }

    @Test
    fun validate_emptyCorrect_returnsEmptyCorrectError() {
        assertEquals(
            ValidationResult.Failure(InputError.EMPTY_CORRECT),
            InputValidator.validate("10", "")
        )
    }

    @Test
    fun validate_correctOutsideRangeOrNonInteger_returnsInvalidCorrectError() {
        listOf("-1", "11", "2.5", "text").forEach { correct ->
            assertEquals(
                ValidationResult.Failure(InputError.INVALID_CORRECT),
                InputValidator.validate("10", correct)
            )
        }
    }

    @Test
    fun validate_boundaryValues_returnsSuccess() {
        assertEquals(ValidationResult.Success(1, 0), InputValidator.validate("1", "0"))
        assertEquals(ValidationResult.Success(10000, 10000), InputValidator.validate("10000", "10000"))
    }
}
