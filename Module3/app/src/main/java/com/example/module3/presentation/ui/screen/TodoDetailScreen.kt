package com.example.module3.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.module3.R
import com.example.module3.presentation.viewmodel.TodoUiState
import com.example.module3.ui.ScreenHeader

@Composable
fun TodoDetailScreen(id: Int, state: TodoUiState, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ScreenHeader(stringResource(R.string.todo_detail_title), onBack)

        when (state) {
            TodoUiState.Loading -> CircularProgressIndicator()
            TodoUiState.Error -> Text(stringResource(R.string.todo_loading_error))
            is TodoUiState.Content -> {
                val todo = state.todos.firstOrNull { it.id == id }
                if (todo == null) {
                    Text(stringResource(R.string.todo_not_found))
                } else {
                    Text(todo.title, style = MaterialTheme.typography.headlineMedium)
                    Text(todo.description)
                    val status = if (todo.isCompleted) R.string.todo_completed else R.string.todo_pending
                    Text(stringResource(status))
                }
            }
        }
    }
}