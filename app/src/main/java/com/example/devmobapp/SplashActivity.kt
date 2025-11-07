package com.example.devmobapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

object PrefsManager {
    private const val PREFS_NAME = "app_prefs"
    private const val KEY_ONBOARDING_SHOWN = "onboarding_shown"

    fun setOnboardingShown(context: Context, shown: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_ONBOARDING_SHOWN, shown).apply()
    }

    fun isOnboardingShown(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
//        return prefs.getBoolean(KEY_ONBOARDING_SHOWN, false)
        return false
    }
}
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            if (PrefsManager.isOnboardingShown(this)) {
                startActivity(Intent(this, StartingActivity::class.java))
            } else {
                startActivity(Intent(this, Onboarding1Activity::class.java))
            }
            finish()
        }, 2000)
    }
}