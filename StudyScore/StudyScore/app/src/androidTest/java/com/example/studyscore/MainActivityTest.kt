package com.example.studyscore

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.not
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun initialState_errorAndResultAreHidden() {
        onView(withId(R.id.error_text)).check(matches(not(isDisplayed())))
        onView(withId(R.id.result_panel)).check(matches(not(isDisplayed())))
    }

    @Test
    fun calculate_validInput_showsPercentageAndGrade() {
        enterAnswers("20", "17")
        clickCalculate()

        assertResult("85.0%", 4)
        onView(withId(R.id.error_text)).check(matches(not(isDisplayed())))
    }

    @Test
    fun calculate_emptyTotal_showsErrorMessage() {
        clickCalculate()

        onView(withId(R.id.error_text))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.error_empty_total)))
        onView(withId(R.id.result_panel)).check(matches(not(isDisplayed())))
    }

    @Test
    fun calculate_tooManyCorrectAnswers_showsError() {
        enterAnswers("10", "11")
        clickCalculate()

        onView(withId(R.id.error_text))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.error_invalid_correct)))
    }

    @Test
    fun calculate_afterInvalidInput_hidesErrorAndShowsResult() {
        enterAnswers("10", "11")
        clickCalculate()
        onView(withId(R.id.error_text))
            .check(matches(withText(R.string.error_invalid_correct)))

        enterAnswers("10", "9")
        clickCalculate()

        assertResult("90.0%", 5)
        onView(withId(R.id.error_text)).check(matches(not(isDisplayed())))
    }

    @Test
    fun reset_afterCalculation_clearsFormAndHidesResult() {
        enterAnswers("20", "17")
        clickCalculate()
        assertResult("85.0%", 4)

        onView(withId(R.id.reset_button)).perform(scrollTo(), click())

        onView(withId(R.id.total_input)).check(matches(withText("")))
        onView(withId(R.id.correct_input)).check(matches(withText("")))
        onView(withId(R.id.result_panel)).check(matches(not(isDisplayed())))
        onView(withId(R.id.error_text)).check(matches(not(isDisplayed())))
    }

    @Test
    fun recreate_afterCalculation_restoresDisplayedResultAndInputs() {
        enterAnswers("20", "17")
        clickCalculate()
        assertResult("85.0%", 4)

        activityRule.scenario.recreate()

        onView(withId(R.id.total_input)).check(matches(withText("20")))
        onView(withId(R.id.correct_input)).check(matches(withText("17")))
        assertResult("85.0%", 4)
    }

    private fun enterAnswers(total: String, correct: String) {
        onView(withId(R.id.total_input)).perform(scrollTo(), replaceText(total), closeSoftKeyboard())
        onView(withId(R.id.correct_input)).perform(scrollTo(), replaceText(correct), closeSoftKeyboard())
    }

    private fun clickCalculate() {
        onView(withId(R.id.calculate_button)).perform(scrollTo(), click())
    }

    private fun assertResult(percent: String, grade: Int) {
        lateinit var gradeLabel: String
        activityRule.scenario.onActivity {
            gradeLabel = it.getString(R.string.grade_value, grade)
        }
        onView(withId(R.id.percent_text))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
            .check(matches(withText(percent)))
        onView(withId(R.id.grade_text))
            .perform(scrollTo())
            .check(matches(isDisplayed()))
            .check(matches(withText(gradeLabel)))
    }
}
