package com.example.shared.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

import kotlin.time.ExperimentalTime

@Entity(tableName = "categories")
data class Category (
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    val id: Long = 0,
    val name: String,
    val icon: String, // emoji or icon name
    val color: Int,
    val createdAt: Long = 0
)



//@Entity
//data class Category(
//    @PrimaryKey(autoGenerate = true) val id: Long = 0,
//    val title: String,
//    val content: String
//)
