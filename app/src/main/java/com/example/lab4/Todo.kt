package com.example.lab4

data class Todo(
    val id: Long = System.currentTimeMillis(),
    var text: String,
    var isCompleted: Boolean = false
)