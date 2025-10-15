package com.example.todobezbaze

data class TodoItem(
    val id: Int,
    val title: String,
    val isDone: Boolean = false
)