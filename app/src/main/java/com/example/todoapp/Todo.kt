package com.example.todoapp

data class Todo(
    var id: Int = 0,
    var title: String = "",
    var description: String = "",
    var isCompleted: Boolean = false
)
