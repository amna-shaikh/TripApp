//package com.example.shared.dao
//
//import androidx.room.Dao
//import androidx.room.Delete
//import androidx.room.Insert
//import androidx.room.Query
//import com.example.shared.bean.Receipt
//@Dao
//interface ReceiptDao {
//    @Insert
//    fun insertReceipt(receipt: Receipt): Long
//
//    @Delete
//    fun deleteReceipt(receipt: Receipt)
//
////    @Query("SELECT * FROM receipts WHERE expenseId = :expenseId ORDER BY timestamp DESC")
////    fun getReceiptsForExpenseCursor(expenseId: Long): Cursor
//
//    @Query("SELECT * FROM receipts WHERE _id = :receiptId")
//    fun getReceiptById(receiptId: Long): Receipt?
//
//    @Query("DELETE FROM receipts WHERE expenseId = :expenseId")
//    fun deleteReceiptsByExpense(expenseId: Long)
//}