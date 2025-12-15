package com.example.droid7.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.droid7.data.local.TodoJsonDataSource
import com.example.droid7.data.repository.TodoRepositoryImpl
import com.example.droid7.domain.usecase.GetTodosUseCase
import com.example.droid7.domain.usecase.ToggleTodoUseCase
import com.example.droid7.presentation.ui.screen.TodoDetailScreen
import com.example.droid7.presentation.ui.screen.TodoListScreen
import com.example.droid7.presentation.ui.viewmodel.TodoDetailViewModel
import com.example.droid7.presentation.ui.viewmodel.TodoListViewModel
import kotlinx.coroutines.Dispatchers

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val dataSource = TodoJsonDataSource(context)
    val repository = TodoRepositoryImpl(dataSource)
    val getTodosUseCase = GetTodosUseCase(repository)
    val toggleTodoUseCase = ToggleTodoUseCase(repository, Dispatchers.IO)

    NavHost(
        navController = navController,
        startDestination = "todo_list"
    ) {
        composable("todo_list") {
            TodoListScreen(
                viewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        return TodoListViewModel(getTodosUseCase, toggleTodoUseCase) as T
                    }
                }),
                onItemClick = { todoId ->
                    navController.navigate("todo_detail/$todoId")
                },
                onBack = { }
            )
        }

        composable("todo_detail/{todoId}") { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId")?.toIntOrNull()

            if (todoId != null) {
                TodoDetailScreen(
                    todoId = todoId,
                    viewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            return TodoDetailViewModel(repository) as T
                        }
                    }),
                    onBack = { navController.popBackStack() }
                )
            } else {
            }
        }
    }
}