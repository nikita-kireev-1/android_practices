package com.example.module3


import org.junit.Before
import org.junit.Rule
import org.junit.Test
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick

class TodoUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun openTodoList() {
        composeRule.onNodeWithText("TodoList").performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Купить молоко").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun displaysAllThreeTodosFromJson() {
        composeRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesCompletion() {
        val checkbox = composeRule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true)
        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
    }

    @Test
    fun navigatesFromListToDetailAndBack() {
        composeRule.onNodeWithText("Купить молоко").performClick()
        composeRule.onNodeWithText("Детали задачи").assertIsDisplayed()
        composeRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        composeRule.onNodeWithText("Статус: не выполнена").assertIsDisplayed()

        composeRule.onNodeWithText("Назад").performClick()

        composeRule.onNodeWithText("TodoList").assertIsDisplayed()
        composeRule.onNodeWithText("Купить молоко").assertIsDisplayed()
    }
}