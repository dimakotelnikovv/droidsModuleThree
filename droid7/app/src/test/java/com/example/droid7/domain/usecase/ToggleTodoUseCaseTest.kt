package com.example.droid7.domain.usecase

import com.example.droid7.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.verify
import org.mockito.MockitoAnnotations

class ToggleTodoUseCaseTest {

    @Mock
    private lateinit var repository: TodoRepository

    private lateinit var toggleTodoUseCase: ToggleTodoUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        toggleTodoUseCase = ToggleTodoUseCase(repository, Dispatchers.Unconfined)
    }

    @Test
    fun `toggle todo calls repository with correct id`() = runTest {
        val todoId = 1
        toggleTodoUseCase(todoId)
        verify(repository).toggleTodo(todoId)
    }
}