package com.application.todolistapplication.data.local

data class Todo(
    val userId: Int,
    val id: Int,
    val title: String,
    val completed: Boolean
)
