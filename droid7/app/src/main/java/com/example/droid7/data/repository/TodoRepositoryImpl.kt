package com.example.droid7.data.repository

import com.example.droid7.data.local.TodoJsonDataSource
import com.example.droid7.domain.model.TodoItem
import com.example.droid7.domain.repository.TodoRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    private var todosList: List<TodoItem> = emptyList()
    private val scope = CoroutineScope(Dispatchers.IO)

    init {
        loadTodos()
    }

    private fun loadTodos() {
        scope.launch {
            val todoDtos = dataSource.getTodos()
            todosList = todoDtos.map { dto ->
                TodoItem(
                    id = dto.id,
                    title = dto.title,
                    description = dto.description,
                    isCompleted = dto.isCompleted
                )
            }
            _todos.value = todosList
        }
    }

    override fun getTodos(): Flow<List<TodoItem>> = _todos

    override suspend fun toggleTodo(id: Int) {
        todosList = todosList.map { todo ->
            if (todo.id == id) {
                todo.copy(isCompleted = !todo.isCompleted)
            } else {
                todo
            }
        }
        _todos.value = todosList
    }

    override suspend fun getTodoById(id: Int): TodoItem? {
        return todosList.find { it.id == id }
    }
}