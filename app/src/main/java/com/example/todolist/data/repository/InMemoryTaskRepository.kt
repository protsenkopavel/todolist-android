package com.example.todolist.data.repository

import com.example.todolist.domain.model.Task
import com.example.todolist.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class InMemoryTaskRepository : TaskRepository {

    private val tasks = MutableStateFlow(
        listOf(
            Task(1, "Пощупать Compose", false),
            Task(2, "Собрать enterprise-скелет", true)
        )
    )

    override fun observeTasks(): Flow<List<Task>> = tasks

    override suspend fun addTask(title: String) {
        val trimmed = title.trim()
        if (trimmed.isEmpty()) return

        val nextId = (tasks.value.maxOfOrNull { it.id } ?: 0L) + 1L
        tasks.update { current ->
            listOf(Task(nextId, trimmed, false)) + current
        }
    }

    override suspend fun toggleDone(taskId: Long) {
        tasks.update { current ->
            current.map { t ->
                if (t.id == taskId) t.copy(isDone = !t.isDone) else t
            }
        }
    }

    override suspend fun delete(taskId: Long) {
        tasks.update { current -> current.filterNot { it.id == taskId } }
    }
}