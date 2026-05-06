package com.example.tugaspemrogramanmobile

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val email = intent.getStringExtra("email") ?: "-"
        val tvProfileEmail = findViewById<TextView>(R.id.tvProfileEmail)
        tvProfileEmail.text = "Email: $email"

        val btnBack = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
}