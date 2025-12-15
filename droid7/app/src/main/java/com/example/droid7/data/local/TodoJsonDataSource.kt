package com.example.droid7.data.local

import android.content.Context
import com.example.droid7.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(private val context: Context) {
    private val gson = Gson()
    fun getTodos(): List<TodoItemDto> {
        return try {
            val json = context.assets.open("todos.json").bufferedReader().use {
                it.readText()
            }
            val type = object : TypeToken<List<TodoItemDto>>() {}.type
            gson.fromJson(json, type)
        } catch (e: Exception) {
            emptyList()
        }
    }
}