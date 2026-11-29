package com.example.module3

import com.example.module3.data.model.TodoItemDto
import com.example.module3.data.repository.TodoRepositoryImpl
import com.example.module3.domain.usecase.GetTodosUseCase
import com.example.module3.domain.usecase.ToggleTodoUseCase
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Test

class TodoUnitTest {
    private val repository = TodoRepositoryImpl {
        listOf(
            TodoItemDto(1, "Купить молоко", "2 литра", false),
            TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false),
        )
    }
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeItems() = runTest {
        assertEquals(3, getTodos().size)
    }

    @Test
    fun toggleTodoChangesCompletion() = runTest {
        assertFalse(getTodos().first { it.id == 1 }.isCompleted)

        toggleTodo(1)

        assertTrue(getTodos().first { it.id == 1 }.isCompleted)
    }
}