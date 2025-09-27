package com.example.lab4

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(
    private val todoList: MutableList<Todo> = mutableListOf()
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    interface TodoActionListener {
        fun onDeleteTodo(position: Int)
        fun onTodoStatusChanged(position: Int, isCompleted: Boolean)
    }

    var listener: TodoActionListener? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(todoList[position])
    }

    override fun getItemCount(): Int = todoList.size

    fun addTodo(todo: Todo) {
        todoList.add(todo)
        notifyItemInserted(todoList.size - 1)
    }

    fun removeTodo(position: Int) {
        if (position in todoList.indices) {
            todoList.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    fun updateTodo(position: Int, isCompleted: Boolean) {
        if (position in todoList.indices) {
            todoList[position].isCompleted = isCompleted
            notifyItemChanged(position)
        }
    }

    inner class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val todoText: TextView = itemView.findViewById(R.id.todoText)
        private val todoCheckbox: CheckBox = itemView.findViewById(R.id.todoCheckbox)
        private val deleteButton: ImageButton = itemView.findViewById(R.id.deleteButton)

        init {
            deleteButton.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    listener?.onDeleteTodo(position)
                }
            }

            todoCheckbox.setOnCheckedChangeListener { _, isChecked ->
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    listener?.onTodoStatusChanged(position, isChecked)
                }
            }
        }

        fun bind(todo: Todo) {
            todoText.text = todo.text
            todoCheckbox.isChecked = todo.isCompleted
            
            // Apply strikethrough if completed
            if (todo.isCompleted) {
                todoText.paintFlags = todoText.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                todoText.paintFlags = todoText.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }
        }
    }
}