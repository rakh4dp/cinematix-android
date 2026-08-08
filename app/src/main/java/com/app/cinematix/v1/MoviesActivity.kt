package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import android.view.View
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

        val movieType = intent.getStringExtra("MOVIE_TYPE")
        setupMovies(movieType)
        setupBottomNav()

        binding.ivBack.setOnClickListener {
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        val movieType = intent.getStringExtra("MOVIE_TYPE")
        setupMovies(movieType)
    }

    override fun onResume() {
        super.onResume()
        binding.navInclude.bottomNav.selectedItemId = R.id.nav_movies
    }

    private fun setupMovies(type: String?) {
        binding.ivBack.visibility = View.VISIBLE
        
        val movies = when (type) {
            "COMING_SOON" -> {
                binding.tvMoviesTitle.text = "COMING SOON"
                DummyData.comingSoonMovies
            }
            "NOW_PLAYING" -> {
                binding.tvMoviesTitle.text = "NOW PLAYING"
                DummyData.nowPlayingMovies
            }
            else -> {
                binding.tvMoviesTitle.text = "ALL MOVIES"
                DummyData.nowPlayingMovies + DummyData.comingSoonMovies
            }
        }

        binding.rvAllMovies.apply {
            layoutManager = GridLayoutManager(this@MoviesActivity, 2)
            adapter = AllMoviesAdapter(movies)
        }
    }

    private fun setupBottomNav() {
        binding.navInclude.bottomNav.selectedItemId = R.id.nav_movies
        binding.navInclude.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
                R.id.nav_movies -> true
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
}
