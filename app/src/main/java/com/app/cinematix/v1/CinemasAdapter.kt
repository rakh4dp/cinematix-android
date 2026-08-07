package com.app.cinematix.v1

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class CinemasAdapter(private val cinemas: List<Cinema>) :
    RecyclerView.Adapter<CinemasAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCinemaName: TextView = view.findViewById(R.id.tvCinemaName)
        val tvCinemaAddress: TextView = view.findViewById(R.id.tvCinemaAddress)
        val btnOpenMaps: MaterialButton = view.findViewById(R.id.btnOpenMaps)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cinema, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cinema = cinemas[position]

        holder.tvCinemaName.text = cinema.name
        holder.tvCinemaAddress.text = cinema.address

        // Klik Maps → buka Google Maps via Intent
        holder.btnOpenMaps.setOnClickListener {
            val uri = Uri.parse(cinema.mapsUrl)
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            // Kalau Google Maps tidak terinstall, buka di browser
            if (intent.resolveActivity(holder.itemView.context.packageManager) != null) {
                holder.itemView.context.startActivity(intent)
            } else {
                val browserIntent = Intent(Intent.ACTION_VIEW, uri)
                holder.itemView.context.startActivity(browserIntent)
            }
        }
    }

    override fun getItemCount() = cinemas.size
}