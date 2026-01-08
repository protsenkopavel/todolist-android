package com.example.todolist.domain.usecase

import com.example.todolist.domain.repository.TaskRepository

class ToggleTaskDoneUseCase(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long) = repository.toggleDone(taskId)
}