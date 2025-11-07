package com.example.devmobapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onboarding1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.onboarding1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nextButton = findViewById<LinearLayout>(R.id.start_enter_button)
        nextButton.setOnClickListener {
            PrefsManager.setOnboardingShown(this, true)
            val intent = Intent(this, Onboarding2Activity::class.java)
            startActivity(intent)
        }

        val skipButton = findViewById<LinearLayout>(R.id.skip)
        skipButton.setOnClickListener {
            PrefsManager.setOnboardingShown(this, true)
            val intent = Intent(this, StartingActivity::class.java)
            startActivity(intent)
        }
    }
}