package com.example.droid7.domain.usecase

import com.example.droid7.domain.repository.TodoRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class GetTodosUseCaseTest {

    @Mock
    private lateinit var repository: TodoRepository

    private lateinit var getTodosUseCase: GetTodosUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        getTodosUseCase = GetTodosUseCase(repository)
    }

    @Test
    fun `get todos returns three items`() = runTest {
        val mockTodos = listOf(
            com.example.droid7.domain.model.TodoItem(
                id = 1,
                title = "Test 1",
                description = "Desc 1",
                isCompleted = false
            ),
            com.example.droid7.domain.model.TodoItem(
                id = 2,
                title = "Test 2",
                description = "Desc 2",
                isCompleted = true
            ),
            com.example.droid7.domain.model.TodoItem(
                id = 3,
                title = "Test 3",
                description = "Desc 3",
                isCompleted = false
            )
        )
        `when`(repository.getTodos()).thenReturn(flowOf(mockTodos))
        val result = getTodosUseCase()
        result.collect { todos ->
            assertEquals(3, todos.size)
            assertEquals(mockTodos[0].id, todos[0].id)
            assertEquals(mockTodos[1].id, todos[1].id)
            assertEquals(mockTodos[2].id, todos[2].id)
        }
    }
}