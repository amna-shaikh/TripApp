package com.example.shared.bean
// shared/src/commonMain/kotlin/com/example/shared/bean/Todo.kt


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class Todo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,

)