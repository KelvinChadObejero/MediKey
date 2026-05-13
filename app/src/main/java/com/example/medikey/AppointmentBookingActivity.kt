package com.example.medikey

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class AppointmentBookingActivity : AppCompatActivity() {

    private var selectedTime: String = ""
    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment_booking)

        // BACK BUTTON
        val btnBack = findViewById<TextView>(R.id.btnBackBooking)
        btnBack.setOnClickListener { finish() }

        // DOCTOR DATA FROM INTENT
        val doctorName = intent.getStringExtra("doctor_name") ?: "Doctor"
        val doctorSpecialty = intent.getStringExtra("doctor_specialty") ?: "Specialty"

        val tvDoctorName = findViewById<TextView>(R.id.tvDoctorNameBooking)
        val tvDoctorSpecialty = findViewById<TextView>(R.id.tvDoctorSpecialtyBooking)

        tvDoctorName.text = doctorName
        tvDoctorSpecialty.text = doctorSpecialty

        // DATE UI
        val btnPickDate = findViewById<Button>(R.id.btnPickDate)
        val tvSelectedDate = findViewById<TextView>(R.id.tvSelectedDate)

        btnPickDate.setOnClickListener {

            val calendar = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    selectedDate = "$dayOfMonth/${month + 1}/$year"
                    tvSelectedDate.text = selectedDate
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // TIME SLOTS
        val time1 = findViewById<TextView>(R.id.tvTime1)
        val time2 = findViewById<TextView>(R.id.tvTime2)
        val time3 = findViewById<TextView>(R.id.tvTime3)

        fun resetTimes() {
            time1.setBackgroundResource(R.drawable.bg_pill)
            time2.setBackgroundResource(R.drawable.bg_pill)
            time3.setBackgroundResource(R.drawable.bg_pill)
        }

        fun selectTime(view: TextView, time: String) {
            resetTimes()
            view.setBackgroundResource(R.drawable.bg_pill_active)
            selectedTime = time
        }

        time1.setOnClickListener { selectTime(time1, "9:00 AM") }
        time2.setOnClickListener { selectTime(time2, "1:00 PM") }
        time3.setOnClickListener { selectTime(time3, "4:00 PM") }

        // CONFIRM BOOKING
        val btnConfirm = findViewById<Button>(R.id.btnConfirmBooking)

        btnConfirm.setOnClickListener {

            if (selectedDate.isEmpty() || selectedTime.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please select both date and time",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Booked with $doctorName on $selectedDate at $selectedTime",
                Toast.LENGTH_LONG
            ).show()

            val intent = Intent(this, AppointmentHistoryActivity::class.java)

            intent.putExtra("doctor_name", doctorName)
            intent.putExtra("doctor_specialty", doctorSpecialty)
            intent.putExtra("appointment_date", selectedDate)
            intent.putExtra("appointment_time", selectedTime)

            startActivity(intent)
        }
    }
}