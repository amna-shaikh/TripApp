//package com.example.tripapp.viewExpenses
//
//import android.app.Activity
//import android.content.Context
//import android.database.Cursor
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.CursorAdapter
//import android.widget.ImageView
//import android.widget.TextView
//import com.example.tripapp.R
////import com.example.tripapp.db.ExpenseTrackerDatabase
//import java.text.SimpleDateFormat
//import java.util.Date
//import java.util.Locale
//
//class ExpenseCursorAdapter(context: Context, cursor: Cursor?) :
//    CursorAdapter(context, cursor, 0) {
//
//    private val db = ExpenseTrackerDatabase.getDatabase(context)
//
//    override fun newView(context: Context, cursor: Cursor, parent: ViewGroup): View {
//        return LayoutInflater.from(context)
//            .inflate(R.layout.item_expense, parent, false)
//    }
//
//    override fun bindView(view: View, context: Context, cursor: Cursor) {
//        val tvTitle = view.findViewById<TextView>(R.id.tvExpenseTitle)
//        val tvAmount = view.findViewById<TextView>(R.id.tvExpenseAmount)
//        val tvCategory = view.findViewById<TextView>(R.id.tvExpenseCategory)
//        val tvDate = view.findViewById<TextView>(R.id.tvExpenseDate)
//        val tvLocation = view.findViewById<TextView>(R.id.tvExpenseLocation)
//        val ivReceipt = view.findViewById<ImageView>(R.id.ivReceiptIndicator)
//
//        val title = cursor.getString(cursor.getColumnIndexOrThrow("title"))
//        val amount = cursor.getDouble(cursor.getColumnIndexOrThrow("amount"))
//        val categoryId = cursor.getLong(cursor.getColumnIndexOrThrow("categoryId"))
//        val timestamp = cursor.getLong(cursor.getColumnIndexOrThrow("timestamp"))
//        val locationName = cursor.getString(cursor.getColumnIndexOrThrow("locationName"))
//        val expenseId = cursor.getLong(cursor.getColumnIndexOrThrow("_id"))
//
//        tvTitle.text = title
//        tvAmount.text = "₹${String.format("%.2f", amount)}"
//        tvDate.text = formatDate(timestamp)
//
//        if (locationName != null && locationName.isNotEmpty()) {
//            tvLocation.text = "📍 $locationName"
//            tvLocation.visibility = View.VISIBLE
//        } else {
//            tvLocation.visibility = View.GONE
//        }
//
//        // Load category name
//        Thread {
//            val category = db.categoryDao().getCategoryById(categoryId)
//            (context as? Activity)?.runOnUiThread {
//                tvCategory.text = "${category?.icon ?: ""} ${category?.name ?: "Unknown"}"
//            }
//        }.start()
//
//        // Check if receipt exists
//        ivReceipt.visibility = View.GONE // Default hide
//    }
//
//    private fun formatDate(timestamp: Long): String {
//        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
//        return sdf.format(Date(timestamp))
//    }
//}