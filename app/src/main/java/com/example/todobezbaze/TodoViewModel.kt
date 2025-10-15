package com.example.todobezbaze

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class TodoViewModel : ViewModel() {

    var todos = mutableStateListOf<TodoItem>()
        private set

    private var nextId = 0

    fun addTodo(title: String){
        if(title.isNotBlank()){
            todos.add(TodoItem(nextId++, title))
        }
    }

    fun toggleDone(todo: TodoItem){
        val index = todos.indexOfFirst { it.id == todo.id }
        if (index != -1){
            todos[index] = todos[index].copy(isDone = !todos[index].isDone)
        }
    }

    fun removeTodo(todo: TodoItem){
        todos.remove(todo)
    }
}