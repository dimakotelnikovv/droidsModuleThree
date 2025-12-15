package com.example.droid7.ui

import androidx.compose.material3.Checkbox
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.droid7.presentation.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoCheckboxTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun checkboxTogglesStatus() {
        val checkbox = composeTestRule.onNodeWithTag("checkbox_1")
        checkbox.assertIsDisplayed()
        val initialState = checkbox.fetchSemanticsNode().config[androidx.compose.ui.semantics.SemanticsProperties.ToggleableState]
        checkbox.performClick()
        composeTestRule.waitForIdle()
        val newState = checkbox.fetchSemanticsNode().config[androidx.compose.ui.semantics.SemanticsProperties.ToggleableState]
        assert(initialState != newState)
    }
}