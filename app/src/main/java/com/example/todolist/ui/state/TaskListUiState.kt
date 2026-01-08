package com.example.todolist.ui.state

import com.example.todolist.domain.model.Task

data class TaskListUiState(
    val tasks: List<Task> = emptyList(),
    val newTaskText: String = ""
)
