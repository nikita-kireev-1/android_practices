package com.example.module3.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.module3.presentation.ui.screen.TodoDetailScreen
import com.example.module3.presentation.ui.screen.TodoListScreen
import com.example.module3.presentation.viewmodel.TodoViewModel

internal const val TODO_LIST = "todo_list"
private const val TODO_DETAIL = "todo_detail/{id}"

fun NavGraphBuilder.todoDestinations(
    navController: NavController,
    viewModel: TodoViewModel,
    onBack: () -> Unit,
) {
    composable(TODO_LIST) {
        val state by viewModel.uiState.collectAsStateWithLifecycle()
        TodoListScreen(
            state = state,
            onOpen = { id -> navController.navigate("todo_detail/$id") },
            onToggle = viewModel::onToggle,
            onBack = onBack,
        )
    }
    composable(
        route = TODO_DETAIL,
        arguments = listOf(navArgument("id") { type = NavType.IntType }),
    ) { entry ->
        val id = requireNotNull(entry.arguments).getInt("id")
        val state by viewModel.uiState.collectAsStateWithLifecycle()
        TodoDetailScreen(id, state, onBack)
    }
}