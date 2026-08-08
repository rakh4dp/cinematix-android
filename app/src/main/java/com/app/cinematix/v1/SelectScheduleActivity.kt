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

        binding.ivScheduleBack.setOnClickListener {
            finish()
        }

        val adapter = ScheduleAdapter(com.app.cinematix.v1.utils.DummyData.cinemas) { time, cinema ->
            openSeatSelection(time, cinema)
        }
        binding.rvScheduleCinemas.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        binding.rvScheduleCinemas.adapter = adapter
    }

    private fun openSeatSelection(time: String, cinema: String) {
        val intent = Intent(this, SeatSelectionActivity::class.java)
        intent.putExtra("title", movieTitle)
        intent.putExtra("time", time)
        intent.putExtra("cinema", cinema)
        startActivity(intent)
    }
}
