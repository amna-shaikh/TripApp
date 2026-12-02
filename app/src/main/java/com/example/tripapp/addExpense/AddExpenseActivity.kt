//package com.example.tripapp.addExpense
//
//import android.Manifest
//import android.content.Intent
//import android.content.pm.PackageManager
//import android.graphics.BitmapFactory
//import android.location.Geocoder
//import android.os.Bundle
//import android.os.Environment
//import android.provider.MediaStore
//import android.view.View
//import android.widget.AdapterView
//import android.widget.ArrayAdapter
//import android.widget.Button
//import android.widget.EditText
//import android.widget.ImageView
//import android.widget.Spinner
//import android.widget.TextView
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.core.app.ActivityCompat
//import androidx.core.content.FileProvider
//import com.example.tripapp.R
//import com.example.tripapp.bean.Expense
//import com.example.tripapp.bean.Receipt
//import com.example.tripapp.db.ExpenseTrackerDatabase
//import com.google.android.gms.location.FusedLocationProviderClient
//import com.google.android.gms.location.LocationServices
//import java.io.File
//import java.text.SimpleDateFormat
//import java.util.Date
//import java.util.Locale
//
//class AddExpenseActivity : AppCompatActivity() {
//    private lateinit var db: ExpenseTrackerDatabase
//    private lateinit var fusedLocationClient: FusedLocationProviderClient
//    private lateinit var etTitle: EditText
//    private lateinit var etAmount: EditText
//    private lateinit var etDescription: EditText
//    private lateinit var spinnerCategory: Spinner
//    private lateinit var spinnerPayment: Spinner
//    private lateinit var tvLocation: TextView
//    private lateinit var btnCapture: Button
//    private lateinit var btnSave: Button
//    private lateinit var ivReceipt: ImageView
//
//    private var currentLatitude: Double? = null
//    private var currentLongitude: Double? = null
//    private var locationName: String? = null
//    private var receiptImagePath: String? = null
//    private var categoryId: Long = 0
//
//    private val CAMERA_REQUEST_CODE = 101
//    private val LOCATION_PERMISSION_CODE = 102
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_add_expense)
//
//        db = ExpenseTrackerDatabase.getDatabase(this)
//        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
//
//        initViews()
//        setupCategorySpinner()
//        setupPaymentSpinner()
//        getCurrentLocation()
//
//        btnCapture.setOnClickListener { openCamera() }
//        btnSave.setOnClickListener { saveExpense() }
//    }
//
//    private fun initViews() {
//        etTitle = findViewById(R.id.etExpenseTitle)
//        etAmount = findViewById(R.id.etExpenseAmount)
//        etDescription = findViewById(R.id.etExpenseDescription)
//        spinnerCategory = findViewById(R.id.spinnerCategory)
//        spinnerPayment = findViewById(R.id.spinnerPaymentMethod)
//        tvLocation = findViewById(R.id.tvCurrentLocation)
//        btnCapture = findViewById(R.id.btnCaptureReceipt)
//        btnSave = findViewById(R.id.btnSaveExpense)
//        ivReceipt = findViewById(R.id.ivReceiptPreview)
//    }
//
//    private fun setupCategorySpinner() {
//        Thread {
//            val categories = db.categoryDao().getAllCategories()
//            val categoryNames = categories.map { "${it.icon} ${it.name}" }
//
//            runOnUiThread {
//                val adapter = ArrayAdapter(
//                    this,
//                    android.R.layout.simple_spinner_item,
//                    categoryNames
//                )
//                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
//                spinnerCategory.adapter = adapter
//
//                spinnerCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
//                    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
//                        categoryId = categories[position].id
//                    }
//                    override fun onNothingSelected(parent: AdapterView<*>?) {}
//                }
//            }
//        }.start()
//    }
//
//    private fun setupPaymentSpinner() {
//        val paymentMethods = listOf("Cash", "Card", "UPI", "Net Banking", "Others")
//        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, paymentMethods)
//        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
//        spinnerPayment.adapter = adapter
//    }
//
//    private fun getCurrentLocation() {
//        if (ActivityCompat.checkSelfPermission(
//                this,
//                Manifest.permission.ACCESS_FINE_LOCATION
//            ) != PackageManager.PERMISSION_GRANTED
//        ) {
//            ActivityCompat.requestPermissions(
//                this,
//                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
//                LOCATION_PERMISSION_CODE
//            )
//            return
//        }
//
//        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
//            if (location != null) {
//                currentLatitude = location.latitude
//                currentLongitude = location.longitude
//                getAddressFromLocation(location.latitude, location.longitude)
//            } else {
//                tvLocation.text = "📍 Location not available"
//            }
//        }
//    }
//
//    private fun getAddressFromLocation(lat: Double, lng: Double) {
//        Thread {
//            try {
//                val geocoder = Geocoder(this, Locale.getDefault())
//                val addresses = geocoder.getFromLocation(lat, lng, 1)
//                if (addresses != null && addresses.isNotEmpty()) {
//                    val address = addresses[0]
//                    locationName = address.getAddressLine(0)
//                    runOnUiThread {
//                        tvLocation.text = "📍 $locationName"
//                    }
//                }
//            } catch (e: Exception) {
//                runOnUiThread {
//                    tvLocation.text = "📍 ${String.format("%.4f, %.4f", lat, lng)}"
//                }
//            }
//        }.start()
//    }
//
//    private fun openCamera() {
//        if (ActivityCompat.checkSelfPermission(
//                this,
//                Manifest.permission.CAMERA
//            ) != PackageManager.PERMISSION_GRANTED
//        ) {
//            ActivityCompat.requestPermissions(
//                this,
//                arrayOf(Manifest.permission.CAMERA),
//                CAMERA_REQUEST_CODE
//            )
//            return
//        }
//
//        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
//        val photoFile = createImageFile()
//        if (photoFile != null) {
//            val photoURI = FileProvider.getUriForFile(
//                this,
//                "${applicationContext.packageName}.fileprovider",
//                photoFile
//            )
//            intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI)
//            startActivityForResult(intent, CAMERA_REQUEST_CODE)
//        }
//    }
//
//    private fun createImageFile(): File? {
//        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
//        val storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
//        return File.createTempFile("RECEIPT_${timeStamp}_", ".jpg", storageDir).apply {
//            receiptImagePath = absolutePath
//        }
//    }
//
//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//        if (requestCode == CAMERA_REQUEST_CODE && resultCode == RESULT_OK) {
//            receiptImagePath?.let { path ->
//                val bitmap = BitmapFactory.decodeFile(path)
//                ivReceipt.setImageBitmap(bitmap)
//                ivReceipt.visibility = View.VISIBLE
//            }
//        }
//    }
//
//    private fun saveExpense() {
//        val title = etTitle.text.toString()
//        val amountStr = etAmount.text.toString()
//        val description = etDescription.text.toString()
//        val paymentMethod = spinnerPayment.selectedItem.toString()
//
//        if (title.isEmpty() || amountStr.isEmpty()) {
//            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show()
//            return
//        }
//
//        val amount = amountStr.toDoubleOrNull() ?: 0.0
//
//        val expense = Expense(
//            categoryId = categoryId,
//            amount = amount,
//            title = title,
//            description = description.ifEmpty { null },
//            latitude = currentLatitude,
//            longitude = currentLongitude,
//            locationName = locationName,
//            paymentMethod = paymentMethod
//        )
//
//        Thread {
//            val expenseId = db.expenseDao().insertExpense(expense)
//
//            // Save receipt if captured
//            receiptImagePath?.let { path ->
//                val receipt = Receipt(
//                    expenseId = expenseId,
//                    filePath = path
//                )
//                db.receiptDao().insertReceipt(receipt)
//            }
//
//            runOnUiThread {
//                Toast.makeText(this, "Expense saved!", Toast.LENGTH_SHORT).show()
//                finish()
//            }
//        }.start()
//    }
//
//    override fun onRequestPermissionsResult(
//        requestCode: Int,
//        permissions: Array<out String>,
//        grantResults: IntArray
//    ) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
//        when (requestCode) {
//            LOCATION_PERMISSION_CODE -> {
//                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    getCurrentLocation()
//                }
//            }
//            CAMERA_REQUEST_CODE -> {
//                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    openCamera()
//                }
//            }
//        }
//    }
//}
