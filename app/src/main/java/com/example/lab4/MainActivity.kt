package com.example.lab4

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity(), TodoAdapter.TodoActionListener {
    
    private lateinit var todoAdapter: TodoAdapter
    private lateinit var todoInput: TextInputEditText
    private lateinit var addButton: Button
    private lateinit var recyclerView: RecyclerView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Initialize views
        todoInput = findViewById(R.id.todoInput)
        addButton = findViewById(R.id.addButton)
        recyclerView = findViewById(R.id.recyclerView)
        
        // Set up RecyclerView
        todoAdapter = TodoAdapter()
        todoAdapter.listener = this
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = todoAdapter
        
        // Set up add button click listener
        addButton.setOnClickListener {
            addTodo()
        }
    }
    
    private fun addTodo() {
        val todoText = todoInput.text.toString().trim()
        if (todoText.isNotEmpty()) {
            val todo = Todo(text = todoText)
            todoAdapter.addTodo(todo)
            todoInput.text?.clear()
            // Scroll to the bottom of the list
            recyclerView.smoothScrollToPosition(todoAdapter.itemCount - 1)
        } else {
            Toast.makeText(this, "Please enter a todo item", Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onDeleteTodo(position: Int) {
        todoAdapter.removeTodo(position)
    }
    
    override fun onTodoStatusChanged(position: Int, isCompleted: Boolean) {
        todoAdapter.updateTodo(position, isCompleted)
    }
}