package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.app.cinematix.v1.databinding.ActivityMoviesBinding
import com.app.cinematix.v1.utils.DummyData

class MoviesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMoviesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoviesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupMovies()
        setupBottomNav()
    }

    override fun onResume() {
        super.onResume()
        binding.bottomNav.selectedItemId = R.id.nav_movies
    }

    private fun setupMovies() {
        // Use AllMoviesAdapter with a grid layout manager
        binding.rvAllMovies.apply {
            layoutManager = GridLayoutManager(this@MoviesActivity, 2)
            adapter = AllMoviesAdapter(DummyData.nowPlayingMovies)
        }
    }

    private fun setupBottomNav() {
        binding.bottomNav.selectedItemId = R.id.nav_movies
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    true
                }
                R.id.nav_cinemas -> {
                    val intent = Intent(this, CinemasActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    true
                }
                R.id.nav_movies -> true
                else -> {
                    // other tabs not implemented yet, just keep it selected visually for now
                    true
                }
            }
        }
    }
}
