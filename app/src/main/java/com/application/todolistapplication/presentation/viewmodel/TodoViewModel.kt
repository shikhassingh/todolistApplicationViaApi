package com.application.todolistapplication.presentation.viewmodel

import android.util.Log
import com.application.todolistapplication.data.local.Todo
import com.application.todolistapplication.domain.repository.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TodoViewModel(private val repository: TodoRepository = TodoRepository()) : ViewModel() {

    private val _todos = MutableStateFlow<List<Todo>>(emptyList())
    val todos: StateFlow<List<Todo>> = _todos

    init {
       fetchTodos()
    }

    private fun fetchTodos() {
        viewModelScope.launch {
            try {
                val todoList = repository.getTodos()
                Log.d("TodoViewModel", "Fetched ${todoList} todos")
                _todos.value = todoList
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}