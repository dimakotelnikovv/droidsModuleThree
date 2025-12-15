package com.example.droid7.domain.usecase

import com.example.droid7.domain.model.TodoItem
import com.example.droid7.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodosUseCase(
    private val repository: TodoRepository
) {
    operator fun invoke(): Flow<List<TodoItem>> = repository.getTodos()
}