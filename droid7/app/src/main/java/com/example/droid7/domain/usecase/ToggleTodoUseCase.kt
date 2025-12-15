package com.example.droid7.domain.usecase

import com.example.droid7.domain.repository.TodoRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class ToggleTodoUseCase(
    private val repository: TodoRepository,
    private val dispatcher: CoroutineDispatcher
) {
    suspend operator fun invoke(id: Int) = withContext(dispatcher) {
        repository.toggleTodo(id)
    }
}