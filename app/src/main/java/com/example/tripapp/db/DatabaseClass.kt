//package com.example.tripapp.db
//
//import android.content.Context
//import androidx.room.Database
//import androidx.room.Room
//import androidx.room.RoomDatabase
//import androidx.sqlite.db.SupportSQLiteDatabase
//import com.example.tripapp.bean.Category
//import com.example.tripapp.bean.Expense
//import com.example.tripapp.bean.Receipt
//import com.example.tripapp.dao.CategoryDao
//import com.example.tripapp.dao.ExpenseDao
//import com.example.tripapp.dao.ReceiptDao
//
//@Database(
//    entities = [Category::class, Expense::class, Receipt::class],
//    version = 1,
//    exportSchema = false
//)
//abstract class ExpenseTrackerDatabase : RoomDatabase() {
//    abstract fun categoryDao(): CategoryDao
//    abstract fun expenseDao(): ExpenseDao
//    abstract fun receiptDao(): ReceiptDao
//
//    companion object {
//        @Volatile
//        private var INSTANCE: ExpenseTrackerDatabase? = null
//
//        fun getDatabase(context: Context): ExpenseTrackerDatabase {
//            return INSTANCE ?: synchronized(this) {
//                val instance = Room.databaseBuilder(
//                    context.applicationContext,
//                    ExpenseTrackerDatabase::class.java,
//                    "expense_tracker_database"
//                )
//                    .addCallback(object : RoomDatabase.Callback() {
//                        override fun onCreate(db: SupportSQLiteDatabase) {
//                            super.onCreate(db)
//                            // Insert default categories
//                            Thread {
//                                val database = getDatabase(context)
//                                insertDefaultCategories(database)
//                            }.start()
//                        }
//                    })
//                    .build()
//                INSTANCE = instance
//                instance
//            }
//        }
//
//        private fun insertDefaultCategories(db: ExpenseTrackerDatabase) {
//            val defaultCategories = listOf(
//                Category(name = "Food", icon = "🍔", color = 0xFFFF5722.toInt()),
//                Category(name = "Transport", icon = "🚗", color = 0xFF2196F3.toInt()),
//                Category(name = "Shopping", icon = "🛍️", color = 0xFF9C27B0.toInt()),
//                Category(name = "Bills", icon = "💡", color = 0xFFFFC107.toInt()),
//                Category(name = "Entertainment", icon = "🎬", color = 0xFFE91E63.toInt()),
//                Category(name = "Health", icon = "🏥", color = 0xFF4CAF50.toInt()),
//                Category(name = "Others", icon = "📦", color = 0xFF607D8B.toInt())
//            )
//            defaultCategories.forEach { db.categoryDao().insertCategory(it) }
//        }
//    }
//}