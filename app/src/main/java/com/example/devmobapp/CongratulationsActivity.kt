package com.example.devmobapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CongratulationsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_congratulations)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.congratulations)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        val enterButton = findViewById<LinearLayout>(R.id.start_enter_button)
//        enterButton.setOnClickListener{
//            intent = Intent(this, AuthActivity::class.java)
//            startActivity(intent)
//        }

    }
}