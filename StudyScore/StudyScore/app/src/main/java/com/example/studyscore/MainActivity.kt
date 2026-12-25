package com.example.studyscore

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var totalInput: EditText
    private lateinit var correctInput: EditText
    private lateinit var errorText: TextView
    private lateinit var resultPanel: View
    private lateinit var percentText: TextView
    private lateinit var gradeText: TextView

    private var displayedError: InputError? = null
    private var displayedResult: ScoreResult? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        totalInput = findViewById(R.id.total_input)
        correctInput = findViewById(R.id.correct_input)
        errorText = findViewById(R.id.error_text)
        resultPanel = findViewById(R.id.result_panel)
        percentText = findViewById(R.id.percent_text)
        gradeText = findViewById(R.id.grade_text)

        findViewById<Button>(R.id.calculate_button).setOnClickListener {
            calculateScore()
        }
        findViewById<Button>(R.id.reset_button).setOnClickListener {
            resetForm()
        }

        // EditText values are restored by Android from their view IDs.
        // Restore the displayed outcome separately after Activity recreation.
        savedInstanceState?.getString(KEY_ERROR)?.let {
            showError(InputError.valueOf(it))
        }
        if (savedInstanceState?.containsKey(KEY_PERCENT) == true) {
            showResult(
                ScoreResult(
                    savedInstanceState.getInt(KEY_PERCENT),
                    savedInstanceState.getInt(KEY_GRADE)
                )
            )
        }
    }

    private fun calculateScore() {
        hideKeyboard()
        when (val input = InputValidator.validate(
            totalInput.text.toString(),
            correctInput.text.toString()
        )) {
            is ValidationResult.Failure -> showError(input.error)
            is ValidationResult.Success -> {
                showResult(ScoreCalculator.calculate(input.total, input.correct))
            }
        }
    }

    private fun showError(error: InputError) {
        displayedError = error
        displayedResult = null
        resultPanel.visibility = View.GONE

        errorText.setText(
            when (error) {
                InputError.EMPTY_TOTAL -> R.string.error_empty_total
                InputError.INVALID_TOTAL -> R.string.error_invalid_total
                InputError.EMPTY_CORRECT -> R.string.error_empty_correct
                InputError.INVALID_CORRECT -> R.string.error_invalid_correct
            }
        )
        errorText.visibility = View.VISIBLE
    }

    private fun showResult(result: ScoreResult) {
        displayedResult = result
        displayedError = null
        errorText.visibility = View.GONE

        percentText.text = ScoreFormatter.formatPercent(result.percentTenths)
        gradeText.text = getString(R.string.grade_value, result.grade)
        resultPanel.visibility = View.VISIBLE
    }

    private fun resetForm() {
        hideKeyboard()
        totalInput.text.clear()
        correctInput.text.clear()
        displayedError = null
        displayedResult = null
        errorText.visibility = View.GONE
        resultPanel.visibility = View.GONE
    }

    private fun hideKeyboard() {
        val manager = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        manager.hideSoftInputFromWindow(totalInput.windowToken, 0)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        displayedError?.let { outState.putString(KEY_ERROR, it.name) }
        displayedResult?.let {
            outState.putInt(KEY_PERCENT, it.percentTenths)
            outState.putInt(KEY_GRADE, it.grade)
        }
    }

    private companion object {
        const val KEY_ERROR = "displayed_error"
        const val KEY_PERCENT = "displayed_percent"
        const val KEY_GRADE = "displayed_grade"
    }
}
