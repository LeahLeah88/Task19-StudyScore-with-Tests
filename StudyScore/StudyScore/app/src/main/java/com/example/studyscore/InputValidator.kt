package com.example.studyscore

enum class InputError {
    EMPTY_TOTAL,
    INVALID_TOTAL,
    EMPTY_CORRECT,
    INVALID_CORRECT
}

sealed interface ValidationResult {
    data class Success(val total: Int, val correct: Int) : ValidationResult
    data class Failure(val error: InputError) : ValidationResult
}

object InputValidator {
    const val MAX_TOTAL = 10_000

    fun validate(totalText: String, correctText: String): ValidationResult {
        val totalInput = totalText.trim()
        if (totalInput.isEmpty()) return ValidationResult.Failure(InputError.EMPTY_TOTAL)

        val total = totalInput.toIntOrNull()
        if (total == null || total !in 1..MAX_TOTAL) {
            return ValidationResult.Failure(InputError.INVALID_TOTAL)
        }

        val correctInput = correctText.trim()
        if (correctInput.isEmpty()) return ValidationResult.Failure(InputError.EMPTY_CORRECT)

        val correct = correctInput.toIntOrNull()
        if (correct == null || correct !in 0..total) {
            return ValidationResult.Failure(InputError.INVALID_CORRECT)
        }

        return ValidationResult.Success(total, correct)
    }
}
