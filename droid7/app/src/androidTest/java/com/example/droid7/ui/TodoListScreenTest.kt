package com.example.droid7.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.droid7.presentation.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoListScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun allThreeTodosFromJsonAreDisplayed() {
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()

        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        composeTestRule.onNodeWithText("Спросить про выходные").assertIsDisplayed()
        composeTestRule.onNodeWithText("Clean Architecture + Compose").assertIsDisplayed()
    }

    @Test
    fun exactlyThreeTodoItemsDisplayed() {
        val milkNodes = composeTestRule
            .onAllNodesWithText("Купить молоко", substring = false)
            .fetchSemanticsNodes()
        assert(milkNodes.size == 1)

        val momNodes = composeTestRule
            .onAllNodesWithText("Позвонить маме", substring = false)
            .fetchSemanticsNodes()
        assert(momNodes.size == 1)

        val hwNodes = composeTestRule
            .onAllNodesWithText("Сделать ДЗ по Android", substring = false)
            .fetchSemanticsNodes()
        assert(hwNodes.size == 1)
    }
}