package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.data.repository.InMemoryTaskRepository
import com.example.todolist.domain.usecase.*
import com.example.todolist.ui.screen.TaskListScreen
import com.example.todolist.ui.theme.TodoListTheme
import com.example.todolist.ui.viewmodel.SimpleViewModelFactory
import com.example.todolist.ui.viewmodel.TaskListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoListTheme {
                val vm = provideTaskListViewModel()
                TaskListScreen(vm)
            }
        }
    }
}

@Composable
private fun provideTaskListViewModel(): TaskListViewModel {
    val repo = InMemoryTaskRepository()

    val observe = ObserveTasksUseCase(repo)
    val add = AddTaskUseCase(repo)
    val toggle = ToggleTaskDoneUseCase(repo)
    val delete = DeleteTaskUseCase(repo)

    return viewModel(
        factory = SimpleViewModelFactory {
            TaskListViewModel(observe, add, toggle, delete)
        }
    )
}