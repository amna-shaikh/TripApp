//package com.example.tripapp.expenseDetail
//
//import android.os.Bundle
//import android.widget.TextView
//import androidx.appcompat.app.AppCompatActivity
//import com.example.tripapp.R
//import com.example.tripapp.db.ExpenseTrackerDatabase
//import java.text.SimpleDateFormat
//import java.util.Date
//import java.util.Locale
//
//class ExpenseDetailActivity : AppCompatActivity() {
//    private lateinit var db: ExpenseTrackerDatabase
//    private var expenseId: Long = 0
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_expense_detail)
//
//        db = ExpenseTrackerDatabase.getDatabase(this)
//        expenseId = intent.getLongExtra("EXPENSE_ID", 0)
//
//        loadExpenseDetails()
//    }
//
//    private fun loadExpenseDetails() {
//        Thread {
//            val expense = db.expenseDao().getExpenseById(expenseId)
//            val category = expense?.let { db.categoryDao().getCategoryById(it.categoryId) }
//
//            runOnUiThread {
//                expense?.let {
//                    findViewById<TextView>(R.id.tvDetailTitle).text = it.title
//                    findViewById<TextView>(R.id.tvDetailAmount).text = "₹${String.format("%.2f", it.amount)}"
//                    findViewById<TextView>(R.id.tvDetailCategory).text = "${category?.icon} ${category?.name}"
//                    findViewById<TextView>(R.id.tvDetailPayment).text = it.paymentMethod
//                    findViewById<TextView>(R.id.tvDetailDescription).text = it.description ?: "No description"
//
//                    if (it.locationName != null) {
//                        findViewById<TextView>(R.id.tvDetailLocation).text = "📍 ${it.locationName}"
//                    } else {
//                        findViewById<TextView>(R.id.tvDetailLocation).text = "No location"
//                    }
//
//                    val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
//                    findViewById<TextView>(R.id.tvDetailDate).text = sdf.format(Date(it.timestamp))
//                }
//            }
//        }.start()
//    }
//}