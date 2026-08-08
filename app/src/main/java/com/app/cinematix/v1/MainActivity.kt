package com.app.cinematix.v1

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.cinematix.v1.databinding.ActivityMainBinding
import com.app.cinematix.v1.utils.DummyData

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNowPlaying()
        setupComingSoon()
        setupBottomNav()
        setupCategoryAndSeeAll()
    }

    override fun onResume() {
        super.onResume()
        binding.navInclude.bottomNav.selectedItemId = R.id.nav_home
    }

    private fun setupNowPlaying() {
        val movies = DummyData.nowPlayingMovies

        binding.rvNowPlaying.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = NowPlayingAdapter(movies)
        }
    }

    private fun setupComingSoon() {
        val movies = DummyData.comingSoonMovies

        binding.rvComingSoon.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = ComingSoonAdapter(movies)
        }
    }

    private fun setupBottomNav() {
        binding.navInclude.bottomNav.selectedItemId = R.id.nav_home

        binding.navInclude.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_movies -> {
                    val intent = Intent(this, MoviesActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
                R.id.nav_cinemas -> {
                    val intent = Intent(this, CinemasActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
                R.id.nav_tickets -> {
                    val intent = Intent(this, TicketsActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
                R.id.nav_profile -> {
                    val intent = Intent(this, ProfileActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
                else -> true
            }
        }
    }

    private fun setupCategoryAndSeeAll() {
        // Category Icons
        binding.layoutMenuPromo.setOnClickListener {
            Toast.makeText(this, "Promo coming soon!", Toast.LENGTH_SHORT).show()
        }
        binding.layoutMenuFood.setOnClickListener {
            Toast.makeText(this, "Food coming soon!", Toast.LENGTH_SHORT).show()
        }
        binding.layoutMenuGenre.setOnClickListener {
            Toast.makeText(this, "Genre coming soon!", Toast.LENGTH_SHORT).show()
        }
        binding.layoutMenuNews.setOnClickListener {
            Toast.makeText(this, "News coming soon!", Toast.LENGTH_SHORT).show()
        }

        binding.tvSeeAllNowPlaying.setOnClickListener {
            val intent = Intent(this, MoviesActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            intent.putExtra("MOVIE_TYPE", "NOW_PLAYING")
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        binding.tvSeeAllComingSoon.setOnClickListener {
            val intent = Intent(this, MoviesActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            intent.putExtra("MOVIE_TYPE", "COMING_SOON")
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}
