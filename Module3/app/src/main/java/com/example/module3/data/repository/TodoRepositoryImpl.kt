package com.example.module3.data.repository

import com.example.module3.data.model.TodoItemDto
import com.example.module3.domain.model.TodoItem
import com.example.module3.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TodoRepositoryImpl(
    private val readTodos: suspend () -> List<TodoItemDto>,
) : TodoRepository {
    private val mutex = Mutex()
    private var todos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        loadTodos()
    }

    override suspend fun toggleTodo(id: Int) = mutex.withLock {
        todos = loadTodos().map { todo ->
            if (todo.id == id) todo.copy(isCompleted = !todo.isCompleted) else todo
        }
    }

    private suspend fun loadTodos(): List<TodoItem> {
        return todos ?: readTodos().map(TodoItemDto::toDomain).also { todos = it }
    }
}