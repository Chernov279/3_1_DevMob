package com.example.devmobapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignUp1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup1)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.signup1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val back = findViewById<LinearLayout>(R.id.back)
        back.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
        val emailInput = findViewById<EditText>(R.id.email_input)
        val passwordInput = findViewById<EditText>(R.id.password_input)
        val passwordReInput = findViewById<EditText>(R.id.password_reinput)
        val passwordToggle = findViewById<ImageView>(R.id.password_toggle)
        val passwordReToggle = findViewById<ImageView>(R.id.password_retoggle)
        val agreeIcon = findViewById<ImageView>(R.id.agree_icon)
        val nextButton = findViewById<LinearLayout>(R.id.start_enter_button)

        val emailError = findViewById<TextView>(R.id.email_error)
        val passError = findViewById<TextView>(R.id.password_error)
        val passReError = findViewById<TextView>(R.id.repassword_error)

        var isPasswordVisible = false
        var isRePasswordVisible = false
        var isAgreed = false

        fun validateFields(): Boolean {
            var valid = true
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()
            val passwordRe = passwordReInput.text.toString().trim()

            // email
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailError.visibility = View.VISIBLE
                valid = false
            } else {
                emailError.visibility = View.GONE
            }

            // password
            if (password.length < 6) {
                passError.visibility = View.VISIBLE
                valid = false
            } else {
                passError.visibility = View.GONE
            }

            // re-password
            if (passwordRe.isNotEmpty() && password != passwordRe) {
                passReError.visibility = View.VISIBLE
                valid = false
            } else {
                passReError.visibility = View.GONE
            }

            return valid
        }

        fun updateButtonState() {
            val fieldsOk = validateFields()
            if (fieldsOk && isAgreed) {
                nextButton.alpha = 1f
                nextButton.isEnabled = true
            } else {
                nextButton.alpha = 0.5f
                nextButton.isEnabled = false
            }
        }

        passwordToggle.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                passwordInput.inputType = InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD or
                        InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
                passwordToggle.setImageResource(R.drawable.ic_eye_1)
            } else {
                passwordInput.inputType = InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_VARIATION_PASSWORD or
                        InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
                passwordToggle.setImageResource(R.drawable.ic_eye_2)
            }
            passwordInput.setSelection(passwordInput.text.length)
        }

        passwordReToggle.setOnClickListener {
            isRePasswordVisible = !isRePasswordVisible
            if (isRePasswordVisible) {
                passwordReInput.inputType = InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD or
                        InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
                passwordReToggle.setImageResource(R.drawable.ic_eye_1)
            } else {
                passwordReInput.inputType = InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_VARIATION_PASSWORD or
                        InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
                passwordReToggle.setImageResource(R.drawable.ic_eye_2)
            }
            passwordReInput.setSelection(passwordReInput.text.length)
        }

        agreeIcon.setOnClickListener {
            isAgreed = !isAgreed
            if (isAgreed) {
                agreeIcon.setImageResource(R.drawable.ic_check_square_1)
            } else {
                agreeIcon.setImageResource(R.drawable.ic_rectangle_1)
            }
            updateButtonState()
        }

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateButtonState()
            }
        }

        emailInput.addTextChangedListener(watcher)
        passwordInput.addTextChangedListener(watcher)
        passwordReInput.addTextChangedListener(watcher)

        nextButton.setOnClickListener {
            if (validateFields()) {
                startActivity(Intent(this, SignUp2Activity::class.java))
            }
        }

        nextButton.alpha = 0.5f
        nextButton.isEnabled = false
    }
}