package com.example.medikey

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DoctorProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_profile)

        // BACK BUTTON
        val btnBack = findViewById<TextView>(R.id.btnBackProfile)
        btnBack.setOnClickListener {
            finish()
        }

        // GET DATA FROM BROWSE SCREEN
        val doctorName = intent.getStringExtra("doctor_name") ?: "Doctor Name"
        val doctorSpecialty = intent.getStringExtra("doctor_specialty") ?: "Specialty"
        val doctorRating = intent.getStringExtra("doctor_rating") ?: "0.0"
        val doctorExperience = intent.getStringExtra("doctor_experience") ?: "Experience"

        // UI COMPONENTS
        val tvDoctorName = findViewById<TextView>(R.id.tvDoctorName)
        val tvDoctorSpecialty = findViewById<TextView>(R.id.tvDoctorSpecialty)
        val tvDoctorRating = findViewById<TextView>(R.id.tvDoctorRating)
        val tvDoctorExperience = findViewById<TextView>(R.id.tvDoctorExperience)

        val btnBook = findViewById<Button>(R.id.btnBook)

        // SET DATA
        tvDoctorName.text = doctorName
        tvDoctorSpecialty.text = doctorSpecialty
        tvDoctorRating.text = "⭐ $doctorRating"
        tvDoctorExperience.text = doctorExperience

        // BOOK BUTTON → GO TO APPOINTMENT BOOKING SCREEN
        btnBook.setOnClickListener {
            val intent = Intent(this, AppointmentBookingActivity::class.java)

            intent.putExtra("doctor_name", doctorName)
            intent.putExtra("doctor_specialty", doctorSpecialty)

            startActivity(intent)
        }
    }
}