package com.dev.sarfi.notesapp.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dev.sarfi.notesapp.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // 2 Seconds ka delay lagane ke liye Handler use karenge
        Handler(Looper.getMainLooper()).postDelayed({

            // Splash se MainActivity par jaane ke liye Intent
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // finish() zaroori hai taake jab user MainActivity par back dabaye to wapas splash na khule
            finish()

        }, 2000) // 2000 milliseconds = 2 seconds
    }
}
