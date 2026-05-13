package com.example.medikey

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DoctorAdapter(
    private val doctorList: List<Doctor>
) : RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder>() {

    class DoctorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvDoctorName)
        val specialty: TextView = itemView.findViewById(R.id.tvDoctorSpecialty)
        val rating: TextView = itemView.findViewById(R.id.tvDoctorRating)
        val experience: TextView = itemView.findViewById(R.id.tvDoctorExperience)
        val btnBook: Button = itemView.findViewById(R.id.btnBook)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoctorViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_doctor, parent, false)

        return DoctorViewHolder(view)
    }

    override fun onBindViewHolder(holder: DoctorViewHolder, position: Int) {

        val doctor = doctorList[position]

        holder.name.text = doctor.name
        holder.specialty.text = doctor.specialty
        holder.rating.text = "⭐ ${doctor.rating}"
        holder.experience.text = doctor.experience

        holder.btnBook.setOnClickListener {
            val intent = Intent(holder.itemView.context, AppointmentBookingActivity::class.java)
            intent.putExtra("doctor_name", doctor.name)
            intent.putExtra("doctor_specialty", doctor.specialty)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = doctorList.size
}