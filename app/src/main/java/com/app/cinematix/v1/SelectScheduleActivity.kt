package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.app.cinematix.v1.databinding.ActivitySelectScheduleBinding

class SelectScheduleActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectScheduleBinding
    private var movieTitle = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelectScheduleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        movieTitle = intent.getStringExtra("title") ?: "Movie Title"
        binding.tvScheduleMovieTitle.text = movieTitle

        binding.ivSelectScheduleBack.setOnClickListener {
            finish()
        }

        val adapter = ScheduleAdapter(com.app.cinematix.v1.utils.DummyData.cinemas) { time, cinema ->
            openSeatSelection(time, cinema)
        }
        binding.rvScheduleCinemas.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        binding.rvScheduleCinemas.adapter = adapter
        
        calculateDistances(adapter)
    }

    private fun calculateDistances(adapter: ScheduleAdapter) {
        if (androidx.core.app.ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            val fusedLocationClient = com.google.android.gms.location.LocationServices.getFusedLocationProviderClient(this)
            val priority = com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY
            fusedLocationClient.getCurrentLocation(priority, null).addOnSuccessListener { location ->
                if (location != null) {
                    val cinemas = com.app.cinematix.v1.utils.DummyData.cinemas
                    for (cinema in cinemas) {
                        val results = FloatArray(1)
                        android.location.Location.distanceBetween(location.latitude, location.longitude, cinema.lat, cinema.lng, results)
                        cinema.distance = (results[0] / 1000.0)
                        cinema.distanceText = String.format(java.util.Locale.US, "%.1f km", cinema.distance)
                    }
                    val sortedCinemas = cinemas.sortedBy { it.distance }
                    // Re-instantiate or update adapter
                    val newAdapter = ScheduleAdapter(sortedCinemas) { time, cinema ->
                        openSeatSelection(time, cinema)
                    }
                    binding.rvScheduleCinemas.adapter = newAdapter
                }
            }
        }
    }

    private fun openSeatSelection(time: String, cinema: String) {
        val intent = Intent(this, SeatSelectionActivity::class.java)
        intent.putExtra("title", movieTitle)
        intent.putExtra("time", time)
        intent.putExtra("cinema", cinema)
        startActivity(intent)
    }
}
