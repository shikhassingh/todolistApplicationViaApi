package com.application.todolistapplication.data.remote

import com.application.todolistapplication.data.local.Todo
import retrofit2.http.GET

interface TodoApiService {
    @GET("todos")
    suspend fun getTodos(): List<Todo>
}