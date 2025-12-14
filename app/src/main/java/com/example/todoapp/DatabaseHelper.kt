package com.example.todoapp

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    
    companion object {
        private const val DATABASE_NAME = "TodoDatabase.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_TODO = "todos"
        private const val COLUMN_ID = "id"
        private const val COLUMN_TITLE = "title"
        private const val COLUMN_DESCRIPTION = "description"
        private const val COLUMN_COMPLETED = "completed"
    }
    
    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = "CREATE TABLE $TABLE_TODO (" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_TITLE TEXT, " +
                "$COLUMN_DESCRIPTION TEXT, " +
                "$COLUMN_COMPLETED INTEGER)"
        db?.execSQL(createTable)
    }
    
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_TODO")
        onCreate(db)
    }
    
    fun addTodo(todo: Todo): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COLUMN_TITLE, todo.title)
        values.put(COLUMN_DESCRIPTION, todo.description)
        values.put(COLUMN_COMPLETED, if (todo.isCompleted) 1 else 0)
        
        val id = db.insert(TABLE_TODO, null, values)
        db.close()
        return id
    }
    
    fun getAllTodos(): ArrayList<Todo> {
        val todoList = ArrayList<Todo>()
        val selectQuery = "SELECT * FROM $TABLE_TODO"
        val db = this.readableDatabase
        val cursor: Cursor? = db.rawQuery(selectQuery, null)
        
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    val todo = Todo()
                    todo.id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
                    todo.title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE))
                    todo.description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION))
                    todo.isCompleted = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_COMPLETED)) == 1
                    todoList.add(todo)
                } while (cursor.moveToNext())
            }
            cursor.close()
        }
        db.close()
        return todoList
    }
    
    fun getTodo(id: Int): Todo? {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_TODO,
            arrayOf(COLUMN_ID, COLUMN_TITLE, COLUMN_DESCRIPTION, COLUMN_COMPLETED),
            "$COLUMN_ID=?",
            arrayOf(id.toString()),
            null, null, null
        )
        
        var todo: Todo? = null
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                todo = Todo()
                todo.id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
                todo.title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE))
                todo.description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION))
                todo.isCompleted = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_COMPLETED)) == 1
            }
            cursor.close()
        }
        db.close()
        return todo
    }
    
    fun updateTodo(todo: Todo): Int {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COLUMN_TITLE, todo.title)
        values.put(COLUMN_DESCRIPTION, todo.description)
        values.put(COLUMN_COMPLETED, if (todo.isCompleted) 1 else 0)
        
        val result = db.update(TABLE_TODO, values, "$COLUMN_ID=?", arrayOf(todo.id.toString()))
        db.close()
        return result
    }
    
    fun deleteTodo(id: Int): Int {
        val db = this.writableDatabase
        val result = db.delete(TABLE_TODO, "$COLUMN_ID=?", arrayOf(id.toString()))
        db.close()
        return result
    }
    
    fun getTodosCount(): Int {
        val countQuery = "SELECT * FROM $TABLE_TODO"
        val db = this.readableDatabase
        val cursor = db.rawQuery(countQuery, null)
        val count = cursor.count
        cursor.close()
        db.close()
        return count
    }
}
