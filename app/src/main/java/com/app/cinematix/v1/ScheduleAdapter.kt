package com.app.cinematix.v1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ScheduleAdapter(
    private var cinemas: List<Cinema>,
    private val onTimeClick: (time: String, cinemaName: String) -> Unit
) : RecyclerView.Adapter<ScheduleAdapter.ViewHolder>() {

    fun updateCinemas(newCinemas: List<Cinema>) {
        cinemas = newCinemas
        notifyDataSetChanged()
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCinemaName: TextView = view.findViewById(R.id.tvCinemaName)
        val tvCinemaAddress: TextView = view.findViewById(R.id.tvCinemaAddress)
        val tvCinemaDistance: TextView = view.findViewById(R.id.tvCinemaDistance)
        val btnTime1: Button = view.findViewById(R.id.btnTime1)
        val btnTime2: Button = view.findViewById(R.id.btnTime2)
        val btnTime3: Button = view.findViewById(R.id.btnTime3)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_schedule_cinema, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cinema = cinemas[position]
        holder.tvCinemaName.text = cinema.name
        holder.tvCinemaAddress.text = cinema.address
        holder.tvCinemaDistance.text = cinema.distanceText
        
        // Simple mock data based on position
        val times = if (position % 2 == 0) {
            listOf("10:00", "12:30", "15:30")
        } else {
            listOf("11:15", "14:30", "19:45")
        }
        
        holder.btnTime1.text = times[0]
        holder.btnTime2.text = times[1]
        holder.btnTime3.text = times[2]
        
        setupTimeButton(holder.btnTime1, times[0], cinema.name)
        setupTimeButton(holder.btnTime2, times[1], cinema.name)
        setupTimeButton(holder.btnTime3, times[2], cinema.name)
    }

    private var isTodaySelected = true

    fun setTodaySelected(isToday: Boolean) {
        isTodaySelected = isToday
        notifyDataSetChanged()
    }

    private fun setupTimeButton(button: Button, timeString: String, cinemaName: String) {
        if (isTodaySelected) {
            try {
                val parts = timeString.split(":")
                val hour = parts[0].toInt()
                val minute = parts[1].toInt()
                
                val now = java.util.Calendar.getInstance()
                val currentHour = now.get(java.util.Calendar.HOUR_OF_DAY)
                val currentMinute = now.get(java.util.Calendar.MINUTE)
                
                if (hour < currentHour || (hour == currentHour && minute <= currentMinute)) {
                    button.isEnabled = false
                    button.alpha = 0.4f
                } else {
                    button.isEnabled = true
                    button.alpha = 1.0f
                }
            } catch (e: Exception) {
                button.isEnabled = true
                button.alpha = 1.0f
            }
        } else {
            button.isEnabled = true
            button.alpha = 1.0f
        }
        
        button.setOnClickListener { onTimeClick(timeString, cinemaName) }
    }

    override fun getItemCount() = cinemas.size
}
