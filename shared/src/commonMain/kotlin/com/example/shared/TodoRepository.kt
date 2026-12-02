package com.example.shared

// shared/src/commonMain/kotlin/com/example/shared/repository/TodoRepository.kt

import com.example.shared.AppDatabase
import com.example.shared.bean.Todo
import kotlinx.coroutines.flow.Flow

class TodoRepository(private val database: AppDatabase) {
    private val todoDao = database.getTodoDao()

    fun getAllTodos(): Flow<List<Todo>> = todoDao.getAllTodos()

    suspend fun addTodo(todo: Todo) {
        todoDao.insert(todo)
    }

    suspend fun updateTodo(todo: Todo) {
        todoDao.update(todo)
    }

    suspend fun deleteTodo(todo: Todo) {
        todoDao.delete(todo)
    }

    suspend fun getTodoById(id: Int): Todo? {
        return todoDao.getTodoById(id)
    }

    suspend fun deleteAllTodos() {
        todoDao.deleteAll()
    }
}