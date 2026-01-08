package com.example.todolist.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.usecase.AddTaskUseCase
import com.example.todolist.domain.usecase.DeleteTaskUseCase
import com.example.todolist.domain.usecase.ObserveTasksUseCase
import com.example.todolist.domain.usecase.ToggleTaskDoneUseCase
import com.example.todolist.ui.state.TaskListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskListViewModel(
    private val observeTasks: ObserveTasksUseCase,
    private val addTask: AddTaskUseCase,
    private val toggleDone: ToggleTaskDoneUseCase,
    private val deleteTask: DeleteTaskUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(TaskListUiState())
    val state: StateFlow<TaskListUiState> = _state

    init {
        viewModelScope.launch {
            observeTasks().collect { tasks ->
                _state.update { it.copy(tasks = tasks) }
            }
        }
    }

    fun onNewTaskTextChanged(text: String) {
        _state.update { it.copy(newTaskText = text) }
    }

    fun onAddClicked() {
        val text = state.value.newTaskText
        viewModelScope.launch {
            addTask(text)
            _state.update { it.copy(newTaskText = "") }
        }
    }

    fun onToggleDone(taskId: Long) {
        viewModelScope.launch { toggleDone(taskId) }
    }

    fun onDelete(taskId: Long) {
        viewModelScope.launch { deleteTask(taskId) }
    }
}