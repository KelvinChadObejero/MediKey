package com.example.medikey

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val doctors = findViewById<LinearLayout>(R.id.cardDoctors)
        val shop = findViewById<LinearLayout>(R.id.cardShop)
        val history = findViewById<LinearLayout>(R.id.cardHistory)

        doctors.setOnClickListener {
            startActivity(Intent(this, BrowseDoctorsActivity::class.java))
        }

        shop.setOnClickListener {
            startActivity(Intent(this, KeyShopActivity::class.java))
        }

        history.setOnClickListener {
            startActivity(Intent(this, AppointmentHistoryActivity::class.java))
        }
    }
}