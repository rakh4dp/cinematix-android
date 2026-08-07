package com.app.cinematix.v1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.cinematix.v1.databinding.ActivityCinemasBinding

class CinemasActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCinemasBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCinemasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCinemas()

        // Tombol back
        binding.ivCinemaBack.setOnClickListener {
            finish()
        }
    }

    private fun setupCinemas() {
        val cinemas = listOf(
            Cinema(
                name = "CGV Grand Indonesia",
                address = "Grand Indonesia Shopping Town, Jakarta Pusat",
                mapsUrl = "https://maps.google.com/?q=CGV+Grand+Indonesia"
            ),
            Cinema(
                name = "CGV Cinemas Blitz Megaplex",
                address = "Paris Van Java Mall, Bandung",
                mapsUrl = "https://maps.google.com/?q=CGV+Paris+Van+Java"
            ),
            Cinema(
                name = "XXI Plaza Senayan",
                address = "Plaza Senayan, Jl. Asia Afrika, Jakarta Pusat",
                mapsUrl = "https://maps.google.com/?q=XXI+Plaza+Senayan"
            ),
            Cinema(
                name = "XXI Summarecon Mal Serpong",
                address = "Summarecon Mal Serpong, Tangerang",
                mapsUrl = "https://maps.google.com/?q=XXI+Summarecon+Serpong"
            ),
            Cinema(
                name = "Cinepolis Lippo Mall Puri",
                address = "Lippo Mall Puri, Jakarta Barat",
                mapsUrl = "https://maps.google.com/?q=Cinepolis+Lippo+Mall+Puri"
            ),
            Cinema(
                name = "Cinepolis Mall of Indonesia",
                address = "Mall of Indonesia, Kelapa Gading, Jakarta Utara",
                mapsUrl = "https://maps.google.com/?q=Cinepolis+Mall+of+Indonesia"
            ),
            Cinema(
                name = "IMAX Gandaria City",
                address = "Gandaria City Mall, Jakarta Selatan",
                mapsUrl = "https://maps.google.com/?q=IMAX+Gandaria+City"
            ),
            Cinema(
                name = "Platinum Cineplex Bekasi",
                address = "Bekasi Square, Kota Bekasi",
                mapsUrl = "https://maps.google.com/?q=Platinum+Cineplex+Bekasi"
            )
        )

        binding.rvCinemas.apply {
            layoutManager = LinearLayoutManager(this@CinemasActivity)
            adapter = CinemasAdapter(cinemas)
        }
    }
}