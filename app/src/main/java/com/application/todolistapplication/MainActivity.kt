package com.application.todolistapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.application.todolistapplication.presentation.ui.TodoScreen
import com.application.todolistapplication.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel = TodoViewModel()
            TodoScreen(viewModel)
        }
    }
}