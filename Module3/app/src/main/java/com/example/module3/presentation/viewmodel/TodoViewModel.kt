package com.example.module3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module3.domain.model.TodoItem
import com.example.module3.domain.usecase.GetTodosUseCase
import com.example.module3.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data class Content(val todos: List<TodoItem>) : TodoUiState
    data object Error : TodoUiState
}

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase,
) : ViewModel() {
    private val updateMutex = Mutex()
    private val _uiState = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        update()
    }

    fun onToggle(id: Int) {
        update { toggleTodo(id) }
    }

    private fun update(action: suspend () -> Unit = {}) {
        viewModelScope.launch {
            updateMutex.withLock {
                try {
                    action()
                    _uiState.value = TodoUiState.Content(getTodos())
                } catch (exception: CancellationException) {
                    throw exception
                } catch (_: Exception) {
                    _uiState.value = TodoUiState.Error
                }
            }
        }
    }
}