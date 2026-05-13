package com.example.medikey

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AppointmentHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment_history)

        // BACK BUTTON

        val btnBack = findViewById<TextView>(R.id.btnBackHistory)

        btnBack.setOnClickListener {
            finish()
        }

        // GET DATA FROM BOOKING SCREEN

        val doctorName = intent.getStringExtra("doctor_name")
        val doctorSpecialty = intent.getStringExtra("doctor_specialty")
        val appointmentDate = intent.getStringExtra("appointment_date")
        val appointmentTime = intent.getStringExtra("appointment_time")

        // UI COMPONENTS

        val tvDoctorName =
            findViewById<TextView>(R.id.tvDoctorNameHistory)

        val tvDoctorSpecialty =
            findViewById<TextView>(R.id.tvDoctorSpecialtyHistory)

        val tvAppointmentDate =
            findViewById<TextView>(R.id.tvAppointmentDate)

        val tvAppointmentTime =
            findViewById<TextView>(R.id.tvAppointmentTime)

        val btnCancel =
            findViewById<Button>(R.id.btnCancelAppointment)

        // SET DATA

        tvDoctorName.text = doctorName
        tvDoctorSpecialty.text = doctorSpecialty
        tvAppointmentDate.text = appointmentDate
        tvAppointmentTime.text = appointmentTime

        // CANCEL BUTTON

        btnCancel.setOnClickListener {

            Toast.makeText(
                this,
                "Appointment Cancelled",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}