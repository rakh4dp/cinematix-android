package com.app.cinematix.v1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ScheduleAdapter(
    private val cinemas: List<Cinema>,
    private val onTimeClick: (time: String, cinemaName: String) -> Unit
) : RecyclerView.Adapter<ScheduleAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCinemaName: TextView = view.findViewById(R.id.tvCinemaName)
        val tvCinemaFormat: TextView = view.findViewById(R.id.tvCinemaFormat)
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
        
        // Simple mock data based on position
        if (position % 2 == 0) {
            holder.tvCinemaFormat.text = "2D • Rp 50.000"
            holder.btnTime1.text = "13:00"
            holder.btnTime2.text = "15:30"
            holder.btnTime3.text = "18:00"
        } else {
            holder.tvCinemaFormat.text = "IMAX • Rp 75.000"
            holder.btnTime1.text = "14:30"
            holder.btnTime2.text = "17:00"
            holder.btnTime3.text = "19:45"
        }

        holder.btnTime1.setOnClickListener { onTimeClick(holder.btnTime1.text.toString(), cinema.name) }
        holder.btnTime2.setOnClickListener { onTimeClick(holder.btnTime2.text.toString(), cinema.name) }
        holder.btnTime3.setOnClickListener { onTimeClick(holder.btnTime3.text.toString(), cinema.name) }
    }

    override fun getItemCount() = cinemas.size
}
