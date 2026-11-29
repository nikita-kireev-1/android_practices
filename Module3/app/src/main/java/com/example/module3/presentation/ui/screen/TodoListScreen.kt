package com.example.module3.presentation.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.module3.R
import com.example.module3.domain.model.TodoItem
import com.example.module3.presentation.ui.component.TodoRow
import com.example.module3.presentation.viewmodel.TodoUiState
import com.example.module3.ui.ScreenHeader

@Composable
fun TodoListScreen(
    state: TodoUiState,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    onBack: () -> Unit,
) {
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        ScreenHeader(stringResource(R.string.todo_list_title), onBack)

        when (state) {
            TodoUiState.Loading -> CircularProgressIndicator()
            TodoUiState.Error -> Text(stringResource(R.string.todo_loading_error))
            is TodoUiState.Content -> LazyColumn {
                items(state.todos, key = TodoItem::id) { todo ->
                    TodoRow(
                        todo = todo,
                        onOpen = { onOpen(todo.id) },
                        onToggle = { onToggle(todo.id) },
                    )
                }
            }
        }
    }
}