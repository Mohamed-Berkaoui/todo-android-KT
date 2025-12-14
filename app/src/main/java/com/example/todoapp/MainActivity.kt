package com.example.todoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var recyclerView: RecyclerView
    private lateinit var todoAdapter: TodoAdapter
    private lateinit var addButton: Button
    private var todoList = ArrayList<Todo>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        databaseHelper = DatabaseHelper(this)
        
        recyclerView = findViewById(R.id.recyclerView)
        addButton = findViewById(R.id.buttonAdd)
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        todoAdapter = TodoAdapter(this, todoList)
        recyclerView.adapter = todoAdapter
        
        loadTodos()
        
        addButton.setOnClickListener {
            val intent = Intent(this, AddTodoActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun loadTodos() {
        todoList = databaseHelper.getAllTodos()
        todoAdapter.updateList(todoList)
        
        if (todoList.isEmpty()) {
            Toast.makeText(this, "No todos yet. Add one!", Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onResume() {
        super.onResume()
        loadTodos()
    }
}