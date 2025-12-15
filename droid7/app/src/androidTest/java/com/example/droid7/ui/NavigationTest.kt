package com.example.droid7.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.droid7.presentation.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun navigationFromListToDetailAndBack() {
        composeTestRule.onNodeWithText("Todo List").assertIsDisplayed()

        composeTestRule.onNodeWithText("Купить молоко").performClick()

        composeTestRule.onNodeWithText("Todo Detail").assertIsDisplayed()
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Back").performClick()

        composeTestRule.onNodeWithText("Todo List").assertIsDisplayed()
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
    }

    @Test
    fun detailScreenShowsCorrectTodo() {

        composeTestRule.onNodeWithText("Позвонить маме").performClick()

        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Спросить про выходные").assertIsDisplayed()

        composeTestRule.onNodeWithText("Выполнено").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Back").performClick()
    }
}