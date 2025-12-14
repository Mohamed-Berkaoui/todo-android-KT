package com.example.todoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddTodoActivity : AppCompatActivity() {
    
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var titleEditText: EditText
    private lateinit var descriptionEditText: EditText
    private lateinit var saveButton: Button
    private lateinit var cancelButton: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_todo)
        
        databaseHelper = DatabaseHelper(this)
        
        titleEditText = findViewById(R.id.editTextTitle)
        descriptionEditText = findViewById(R.id.editTextDescription)
        saveButton = findViewById(R.id.buttonSave)
        cancelButton = findViewById(R.id.buttonCancel)
        
        saveButton.setOnClickListener {
            val title = titleEditText.text.toString()
            val description = descriptionEditText.text.toString()
            
            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            val todo = Todo()
            todo.title = title
            todo.description = description
            todo.isCompleted = false
            
            val id = databaseHelper.addTodo(todo)
            
            if (id > 0) {
                Toast.makeText(this, "Todo added successfully", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Failed to add todo", Toast.LENGTH_SHORT).show()
            }
        }
        
        cancelButton.setOnClickListener {
            finish()
        }
    }
}
