package com.example.todotracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todotracker.model.SortOption
import com.example.todotracker.model.Task
import com.example.todotracker.model.TaskFilter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.util.Calendar

class TaskViewModel : ViewModel() {
    
    // All tasks (source of truth)
    private val _allTasks = MutableStateFlow<List<Task>>(emptyList())
    
    // Filter state
    private val _currentFilter = MutableStateFlow(TaskFilter.ALL)
    val currentFilter: StateFlow<TaskFilter> = _currentFilter.asStateFlow()
    
    // Search query
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    // Sort option
    private val _sortOption = MutableStateFlow(SortOption.DATE_ASCENDING)
    val sortOption: StateFlow<SortOption> = _sortOption.asStateFlow()
    
    // Filtered, searched, and sorted tasks (displayed to UI)
    val tasks: StateFlow<List<Task>> = combine(
        _allTasks,
        _currentFilter,
        _searchQuery,
        _sortOption
    ) { allTasks, filter, query, sort ->
        allTasks
            .filter { task ->
                // Apply filter
                when (filter) {
                    TaskFilter.ALL -> true
                    TaskFilter.COMPLETED -> task.isCompleted
                    TaskFilter.PENDING -> !task.isCompleted
                }
            }
            .filter { task ->
                // Apply search
                if (query.isBlank()) true
                else task.title.contains(query, ignoreCase = true)
            }
            .let { filteredTasks ->
                // Apply sorting
                when (sort) {
                    SortOption.DATE_ASCENDING -> filteredTasks.sortedBy { it.dueDate ?: Long.MAX_VALUE }
                    SortOption.DATE_DESCENDING -> filteredTasks.sortedByDescending { it.dueDate ?: Long.MIN_VALUE }
                    SortOption.COMPLETION_STATUS -> filteredTasks.sortedBy { it.isCompleted }
                    SortOption.TITLE -> filteredTasks.sortedBy { it.title.lowercase() }
                }
            }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    
    // Statistics
    val taskStats: StateFlow<TaskStats> = _allTasks
        .combine(_allTasks) { tasks, _ ->
            TaskStats(
                total = tasks.size,
                completed = tasks.count { it.isCompleted },
                pending = tasks.count { !it.isCompleted },
                overdue = tasks.count { task ->
                    task.dueDate != null && 
                    task.dueDate < System.currentTimeMillis() && 
                    !task.isCompleted
                }
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = TaskStats(0, 0, 0, 0)
        )
    
    fun addTask(title: String, description: String, dueDate: Long? = null) {
        val newTask = Task(
            title = title,
            description = description,
            isCompleted = false,
            dueDate = dueDate
        )
        _allTasks.update { currentTasks ->
            currentTasks + newTask
        }
    }
    
    fun deleteTask(task: Task) {
        _allTasks.update { currentTasks ->
            currentTasks.filter { it.id != task.id }
        }
    }
    
    fun toggleTaskCompletion(task: Task) {
        _allTasks.update { currentTasks ->
            currentTasks.map { currentTask ->
                if (currentTask.id == task.id) {
                    currentTask.copy(isCompleted = !currentTask.isCompleted)
                } else {
                    currentTask
                }
            }
        }
    }
    
    fun updateTask(taskId: String, title: String, description: String, dueDate: Long? = null) {
        _allTasks.update { currentTasks ->
            currentTasks.map { task ->
                if (task.id == taskId) {
                    task.copy(title = title, description = description, dueDate = dueDate)
                } else {
                    task
                }
            }
        }
    }
    
    fun setFilter(filter: TaskFilter) {
        _currentFilter.value = filter
    }
    
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }
    
    fun setSortOption(option: SortOption) {
        _sortOption.value = option
    }
    
    fun clearSearch() {
        _searchQuery.value = ""
    }
}

data class TaskStats(
    val total: Int,
    val completed: Int,
    val pending: Int,
    val overdue: Int
)
