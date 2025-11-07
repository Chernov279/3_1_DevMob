package com.example.devmobapp

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Calendar

class SignUp3Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup3)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.signup3)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val licenseNumberInput = findViewById<EditText>(R.id.license_number_input)
        val issueDateInput = findViewById<EditText>(R.id.issue_date_input)
        val nextButton = findViewById<LinearLayout>(R.id.start_enter_button)
        val back = findViewById<ImageView>(R.id.back)

        val errorLicenseNumber = findViewById<TextView>(R.id.error_licenseNumber)
        val errorIssueDate = findViewById<TextView>(R.id.error_issueDate)

        back.setOnClickListener {
            val intent = Intent(this, SignUp2Activity::class.java)
            startActivity(intent)
        }
        nextButton.alpha = 0.5f
        nextButton.isEnabled = false

        fun updateButtonState() : Boolean{
            val licenseNumber = licenseNumberInput.text.toString().trim()
            val issueDate = issueDateInput.text.toString().trim()

            var isValid = true

            if (licenseNumber.isEmpty()) {
                errorLicenseNumber.visibility = View.VISIBLE
                isValid = false
            } else {
                errorLicenseNumber.visibility = View.INVISIBLE
            }

            if (issueDate.isEmpty()) {
                errorLicenseNumber.visibility = View.VISIBLE
                errorLicenseNumber.text = "Поле не может быть пустым"
                isValid = false
            } else {

                errorIssueDate.visibility = View.INVISIBLE
                }


            if (isValid){
                nextButton.alpha = 1f
                nextButton.isEnabled = true
            } else {
                nextButton.alpha = 0.5f
                nextButton.isEnabled = false
            }
            return isValid
        }
        issueDateInput.inputType = InputType.TYPE_NULL
        issueDateInput.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    val formatted = "%02d.%02d.%04d".format(dayOfMonth, month + 1, year)
                    issueDateInput.setText(formatted)
                    updateButtonState()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateButtonState()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        licenseNumberInput.addTextChangedListener(watcher)
        issueDateInput.addTextChangedListener(watcher)

        nextButton.setOnClickListener {
            if (updateButtonState()) {
                startActivity(Intent(this, CongratulationsActivity::class.java))
            }
        }
    }
}