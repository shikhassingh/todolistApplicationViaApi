package com.application.todolistapplication.domain.repository

import com.application.todolistapplication.data.local.Todo
import com.application.todolistapplication.data.remote.RetrofitInstance

class TodoRepository {
    suspend fun getTodos(): List<Todo> {
        return RetrofitInstance.api.getTodos()
    }
}