package com.example.todotracker.model

import java.util.UUID

data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val isCompleted: Boolean = false,
    val dueDate: Long? = null // Timestamp in milliseconds, null if no due date
)
