//package com.example.shared.dao
//
//
//import androidx.room.Dao
//import androidx.room.Delete
//import androidx.room.Query
//import androidx.room.Update
//import androidx.room.Insert
//import com.example.shared.bean.Expense
//
//@Dao
//interface ExpenseDao {
//    @Insert
//    fun insertExpense(expense: Expense): Long
//
//    @Update
//    fun updateExpense(expense: Expense)
//
//    @Delete
//    fun deleteExpense(expense: Expense)
//
////    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
////    fun getAllExpensesCursor(): Cursor
//
////    @Query("SELECT * FROM expenses WHERE categoryId = :categoryId ORDER BY timestamp DESC")
////    fun getExpensesByCategoryCursor(categoryId: Long): Cursor
//
//    @Query("SELECT * FROM expenses WHERE _id = :expenseId")
//    fun getExpenseById(expenseId: Long): Expense?
//
////    @Query("SELECT * FROM expenses WHERE timestamp BETWEEN :startDate AND :endDate ORDER BY timestamp DESC")
////    fun getExpensesByDateRangeCursor(startDate: Long, endDate: Long): Cursor
//
//    @Query("SELECT SUM(amount) FROM expenses")
//    fun getTotalExpenses(): Double?
//
//    @Query("SELECT SUM(amount) FROM expenses WHERE categoryId = :categoryId")
//    fun getTotalByCategoryId(categoryId: Long): Double?
//
//    @Query("SELECT SUM(amount) FROM expenses WHERE timestamp BETWEEN :startDate AND :endDate")
//    fun getTotalByDateRange(startDate: Long, endDate: Long): Double?
//}
