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
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class SignUp2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup2)

        val back = findViewById<ImageView>(R.id.back)
        back.setOnClickListener {
            startActivity(Intent(this, SignUp1Activity::class.java))
        }

        val surnameInput = findViewById<EditText>(R.id.surname_input)
        val nameInput = findViewById<EditText>(R.id.name_input)
        val patronymicInput = findViewById<EditText>(R.id.patronymic_input)
        val dateInput = findViewById<EditText>(R.id.birth_date_input)
        val maleIcon = findViewById<ImageView>(R.id.male_icon)
        val femaleIcon = findViewById<ImageView>(R.id.female_icon)
        val nextButton = findViewById<LinearLayout>(R.id.start_enter_button)

        val errorSurname = findViewById<TextView>(R.id.error_surname)
        val errorName = findViewById<TextView>(R.id.error_name)
        val errorDate = findViewById<TextView>(R.id.error_birthday)

        nextButton.alpha = 0.5f
        nextButton.isEnabled = false
        var gender: String? = null

        fun updateButtonState() : Boolean {
            val surname = surnameInput.text.toString().trim()
            val name = nameInput.text.toString().trim()
            val date = dateInput.text.toString().trim()

            var valid = true

            if (surname.isEmpty()) {
                errorSurname.visibility = View.VISIBLE
                valid = false
            }else {
                errorSurname.visibility = View.INVISIBLE
            }
            if (name.isEmpty()) {
                errorName.visibility = View.VISIBLE
                valid = false
            }else{
                errorName.visibility = View.INVISIBLE
            }
            if (date.isEmpty()) {
                errorDate.text = "Выберите дату рождения"
                errorDate.visibility = View.VISIBLE
                valid = false
            }else{
                errorDate.visibility = View.INVISIBLE
            }

            if (valid && gender != null) {
                nextButton.alpha = 1f
                nextButton.isEnabled = true
            } else {
                nextButton.alpha = 0.5f
                nextButton.isEnabled = false
            }
            return valid
        }

        dateInput.inputType = InputType.TYPE_NULL
        dateInput.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    val formatted = "%02d.%02d.%04d".format(dayOfMonth, month + 1, year)
                    dateInput.setText(formatted)
                    updateButtonState()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        fun updateGenderSelection() {
            when (gender) {
                "male" -> {
                    maleIcon.setImageResource(R.drawable.ic_checkbox_checked)
                    femaleIcon.setImageResource(R.drawable.ic_checkbox_base_1)
                }
                "female" -> {
                    maleIcon.setImageResource(R.drawable.ic_checkbox_base_1)
                    femaleIcon.setImageResource(R.drawable.ic_checkbox_checked)
                }
                else -> {
                    maleIcon.setImageResource(R.drawable.ic_checkbox_base_1)
                    femaleIcon.setImageResource(R.drawable.ic_checkbox_base_1)
                }
            }
            updateButtonState()
        }

        maleIcon.setOnClickListener {
            gender = if (gender == "male") null else "male"
            updateGenderSelection()
        }
        femaleIcon.setOnClickListener {
            gender = if (gender == "female") null else "female"
            updateGenderSelection()
        }

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateButtonState()
            }
        }

        surnameInput.addTextChangedListener(watcher)
        nameInput.addTextChangedListener(watcher)
        patronymicInput.addTextChangedListener(watcher)

        nextButton.alpha = 0.5f
        nextButton.isEnabled = false

        nextButton.setOnClickListener {
            if (updateButtonState()) {
                startActivity(Intent(this, SignUp3Activity::class.java))
            }
        }
    }
}
