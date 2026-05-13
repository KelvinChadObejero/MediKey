package com.example.medikey

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class BrowseDoctorsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_browse_doctors)

        // BACK
        val btnBack = findViewById<TextView>(R.id.btnBack)
        btnBack.setOnClickListener { finish() }

        // SEARCH
        val etSearch = findViewById<EditText>(R.id.etSearch)

        etSearch.setOnEditorActionListener { _, _, _ ->
            Toast.makeText(this, "Searching: ${etSearch.text}", Toast.LENGTH_SHORT).show()
            true
        }

        // PILLS (FIXED IDS)
        val pillAll = findViewById<TextView>(R.id.pillAll)
        val pillCardio = findViewById<TextView>(R.id.pillCardiology)
        val pillDerma = findViewById<TextView>(R.id.pillDerma)
        val pillPedia = findViewById<TextView>(R.id.pillPediatrics)
        val pillOrtho = findViewById<TextView>(R.id.pillOrthopedics)

        fun resetPills() {
            val pills = listOf(pillAll, pillCardio, pillDerma, pillPedia, pillOrtho)

            for (pill in pills) {
                pill.setBackgroundResource(R.drawable.bg_pill)
                pill.setTextColor(ContextCompat.getColor(this, R.color.gray))
            }
        }

        fun activatePill(pill: TextView) {
            resetPills()
            pill.setBackgroundResource(R.drawable.bg_pill_active)
            pill.setTextColor(ContextCompat.getColor(this, R.color.black))
        }

        pillAll.setOnClickListener { activatePill(pillAll) }
        pillCardio.setOnClickListener { activatePill(pillCardio) }
        pillDerma.setOnClickListener { activatePill(pillDerma) }
        pillPedia.setOnClickListener { activatePill(pillPedia) }
        pillOrtho.setOnClickListener { activatePill(pillOrtho) }

        // DOCTOR CARDS
        val doctorCard1 = findViewById<LinearLayout>(R.id.doctorCard1)
        val doctorCard2 = findViewById<LinearLayout>(R.id.doctorCard2)
        val doctorCard4 = findViewById<LinearLayout>(R.id.doctorCard4)

        doctorCard1.setOnClickListener {
            openDoctor("Dr. Maria Reyes", "Cardiologist", "4.9", "10 Years Experience")
        }

        doctorCard2.setOnClickListener {
            openDoctor("Dr. Anton Santos", "Dermatologist", "4.8", "8 Years Experience")
        }

        doctorCard4.setOnClickListener {
            openDoctor("Dr. Bruno Torres", "Orthopedic", "4.7", "12 Years Experience")
        }
    }

    private fun openDoctor(name: String, specialty: String, rating: String, exp: String) {
        val intent = Intent(this, DoctorProfileActivity::class.java)
        intent.putExtra("doctor_name", name)
        intent.putExtra("doctor_specialty", specialty)
        intent.putExtra("doctor_rating", rating)
        intent.putExtra("doctor_experience", exp)
        startActivity(intent)
    }
}