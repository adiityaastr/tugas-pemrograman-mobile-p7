package com.example.tugaspemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val email = intent.getStringExtra("email") ?: "user"
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        tvWelcome.text = "Halo, $email!"

        val btnProfile = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnProfile)
        val btnLogout = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnLogout)

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("email", email)
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            finish()
        }
    }
}