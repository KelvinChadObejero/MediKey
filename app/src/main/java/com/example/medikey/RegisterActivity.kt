package com.example.medikey

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnBackLogin = findViewById<Button>(R.id.btnBackLogin)

        btnRegister.setOnClickListener {

            // TEMPORARY FRONTEND FLOW
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)

        }

        btnBackLogin.setOnClickListener {
            finish()
        }
    }
}