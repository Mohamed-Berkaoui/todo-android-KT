package com.example.todoapp

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ViewTodoActivity : AppCompatActivity() {
    
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var titleTextView: TextView
    private lateinit var descriptionTextView: TextView
    private lateinit var completedCheckBox: CheckBox
    private lateinit var deleteButton: Button
    private lateinit var backButton: Button
    private var todoId: Int = 0
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_todo)
        
        databaseHelper = DatabaseHelper(this)
        
        todoId = intent.getIntExtra("TODO_ID", 0)
        
        titleTextView = findViewById(R.id.textViewTitle)
        descriptionTextView = findViewById(R.id.textViewDescription)
        completedCheckBox = findViewById(R.id.checkBoxCompleted)
        deleteButton = findViewById(R.id.buttonDelete)
        backButton = findViewById(R.id.buttonBack)
        
        loadTodoData()
        
        completedCheckBox.setOnClickListener {
            val todo = databaseHelper.getTodo(todoId)
            if (todo != null) {
                todo.isCompleted = completedCheckBox.isChecked
                databaseHelper.updateTodo(todo)
                Toast.makeText(this, "Status updated", Toast.LENGTH_SHORT).show()
            }
        }
        
        deleteButton.setOnClickListener {
            val result = databaseHelper.deleteTodo(todoId)
            if (result > 0) {
                Toast.makeText(this, "Todo deleted successfully", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Failed to delete todo", Toast.LENGTH_SHORT).show()
            }
        }
        
        backButton.setOnClickListener {
            finish()
        }
    }
    
    private fun loadTodoData() {
        val todo = databaseHelper.getTodo(todoId)
        if (todo != null) {
            titleTextView.text = todo.title
            descriptionTextView.text = todo.description
            completedCheckBox.isChecked = todo.isCompleted
        } else {
            Toast.makeText(this, "Todo not found", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
