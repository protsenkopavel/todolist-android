package com.example.todolist.domain.usecase

import com.example.todolist.domain.repository.TaskRepository

class ObserveTasksUseCase(
    private val repository: TaskRepository
) {
    operator fun invoke() = repository.observeTasks()
}