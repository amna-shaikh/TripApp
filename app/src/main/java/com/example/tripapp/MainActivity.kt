package com.example.tripapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.shared.App
import com.example.shared.AppDatabase
import com.example.shared.TodoRepository
import com.example.shared.TodoScreen
import com.example.shared.getDatabaseBuilder
import com.example.shared.getRoomDatabase


class MainActivity : ComponentActivity() {

    private lateinit var database: AppDatabase
    private lateinit var todoRepository: TodoRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Database initialize karo
        database = getRoomDatabase(getDatabaseBuilder(this))
        todoRepository = TodoRepository(database)

        setContent {
            MaterialTheme {
                TodoScreen(repository = todoRepository)
            }
        }
    }
}