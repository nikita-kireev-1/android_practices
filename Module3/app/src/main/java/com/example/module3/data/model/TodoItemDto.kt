package com.example.module3.data.model

import com.example.module3.domain.model.TodoItem

data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
) {
    fun toDomain() = TodoItem(id, title, description, isCompleted)
}