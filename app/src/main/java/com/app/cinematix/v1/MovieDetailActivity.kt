package com.app.cinematix.v1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.app.cinematix.v1.databinding.ActivityMovieDetailBinding
import com.bumptech.glide.Glide

class MovieDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovieDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovieDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari intent
        val title = intent.getStringExtra("title") ?: ""
        val rating = intent.getStringExtra("rating") ?: ""
        val format = intent.getStringExtra("format") ?: "IMAX"
        val genre = intent.getStringExtra("genre") ?: "Genre"
        val duration = intent.getStringExtra("duration") ?: "2h"
        val synopsis = intent.getStringExtra("synopsis") ?: "Synopsis"
        val trailerUrl = intent.getStringExtra("trailerUrl") ?: ""
        val posterUrl = intent.getStringExtra("posterUrl") ?: ""
        val ageRating = intent.getStringExtra("ageRating") ?: "13+"

        // Isi view
        binding.tvDetailTitle.text = title
        if (rating.isEmpty() || rating == "-") {
            binding.llDetailRating.visibility = View.GONE
        } else {
            binding.llDetailRating.visibility = View.VISIBLE
            binding.tvDetailRating.text = rating
        }

        binding.tvDetailFormat.text = format
        binding.tvDetailAgeRating.text = ageRating
        binding.tvDetailGenre.text = genre
        binding.tvDetailDuration.text = duration
        binding.tvDetailSynopsis.text = synopsis

        // Load poster pakai Glide
        Glide.with(this)
            .load(posterUrl)
            .placeholder(R.color.bg_card)
            .error(R.color.bg_card_light)
            .centerCrop()
            .into(binding.ivDetailPoster)

        // Tombol back
        binding.ivBack.setOnClickListener {
            finish()
        }

        // Tombol Watch Trailer → buka YouTube
        binding.btnWatchTrailer.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(trailerUrl))
            startActivity(intent)
        }

        // Tombol Buy Ticket
        binding.btnDetailBuyTicket.setOnClickListener {
            val intent = Intent(this, SelectScheduleActivity::class.java)
            intent.putExtra("title", title)
            startActivity(intent)
        }
    }
}