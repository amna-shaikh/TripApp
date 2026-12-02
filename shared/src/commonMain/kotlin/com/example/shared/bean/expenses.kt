//package com.example.shared.bean
//
//import androidx.room.ColumnInfo
//import androidx.room.Entity
//import androidx.room.PrimaryKey
//import kotlin.time.ExperimentalTime
//
//@Entity(tableName = "expenses")
//data class Expense @OptIn(ExperimentalTime::class) constructor(
//    @PrimaryKey(autoGenerate = true)
//    @ColumnInfo(name = "_id")
//    val id: Long = 0,
//    val categoryId: Long,
//    val amount: Double,
//    val title: String,
//    val description: String?,
//    val latitude: Double?,
//    val longitude: Double?,
//    val locationName: String?,
//    val timestamp: Long = 0,
//    val paymentMethod: String // Cash, Card, UPI, etc.
//)