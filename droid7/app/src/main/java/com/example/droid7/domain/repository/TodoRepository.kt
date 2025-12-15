package com.example.droid7.domain.repository

import com.example.droid7.domain.model.TodoItem
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getTodos(): Flow<List<TodoItem>>
    suspend fun toggleTodo(id: Int)
    suspend fun getTodoById(id: Int): TodoItem?
}