package com.example.todoapp

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(private val context: Context, private var todoList: ArrayList<Todo>) : 
    RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {
    
    private val databaseHelper = DatabaseHelper(context)
    
    class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTextView: TextView = itemView.findViewById(R.id.todoTitle)
        val descriptionTextView: TextView = itemView.findViewById(R.id.todoDescription)
        val completedCheckBox: CheckBox = itemView.findViewById(R.id.todoCheckBox)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = todoList[position]
        holder.titleTextView.text = todo.title
        holder.descriptionTextView.text = todo.description
        holder.completedCheckBox.isChecked = todo.isCompleted
        
        holder.completedCheckBox.setOnClickListener {
            todo.isCompleted = holder.completedCheckBox.isChecked
            databaseHelper.updateTodo(todo)
        }
        
        holder.itemView.setOnClickListener {
            val intent = Intent(context, ViewTodoActivity::class.java)
            intent.putExtra("TODO_ID", todo.id)
            context.startActivity(intent)
        }
    }
    
    override fun getItemCount(): Int {
        return todoList.size
    }
    
    fun updateList(newList: ArrayList<Todo>) {
        todoList = newList
        notifyDataSetChanged()
    }
}
