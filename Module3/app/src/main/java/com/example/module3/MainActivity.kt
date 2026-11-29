package com.example.module3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.module3.data.local.TodoJsonDataSource
import com.example.module3.data.repository.TodoRepositoryImpl
import com.example.module3.domain.usecase.GetTodosUseCase
import com.example.module3.domain.usecase.ToggleTodoUseCase
import com.example.module3.navigation.TODO_LIST
import com.example.module3.navigation.todoDestinations
import com.example.module3.presentation.viewmodel.TodoViewModel
import com.example.module3.ui.theme.Module3Theme

class MainActivity : ComponentActivity() {
    private val todoViewModel: TodoViewModel by viewModels {
        viewModelFactory {
            initializer {
                val dataSource = TodoJsonDataSource(applicationContext)
                val repository = TodoRepositoryImpl(dataSource::getTodos)

                TodoViewModel(
                    getTodos = GetTodosUseCase(repository),
                    toggleTodo = ToggleTodoUseCase(repository),
                )
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                Scaffold { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = TODO_LIST,
                        modifier = Modifier.padding(innerPadding),
                    ) {
                        todoDestinations(
                            navController = navController,
                            viewModel = todoViewModel,
                            onBack = {
                                if (!navController.popBackStack()) {
                                    finish()
                                }
                            },
                        )
                    }
                }
            }
        }
    }
}
