package com.example.module3.data.local

import android.content.Context
import com.example.module3.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(private val context: Context) {
    private val gson = Gson()
    private val todoListType = object : TypeToken<List<TodoItemDto>>() {}.type

    suspend fun getTodos(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        context.assets.open("todos.json").bufferedReader().use { reader ->
            gson.fromJson(reader, todoListType)
        }
    }
}