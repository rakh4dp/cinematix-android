package com.app.cinematix.v1

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.cinematix.v1.databinding.ActivityMainBinding
import com.app.cinematix.v1.utils.DummyData
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import android.location.Geocoder
import java.util.Locale
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNowPlaying()
        setupComingSoon()
        setupBottomNav()
        setupCategoryAndSeeAll()
        
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        requestLocationPermission()
    }

    private fun requestLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION), 100)
        } else {
            fetchLocation()
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            fetchLocation()
        }
    }

    private fun fetchLocation() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return
        }
        val priority = com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY
        fusedLocationClient.getCurrentLocation(priority, null).addOnSuccessListener { location ->
            if (location != null) {
                try {
                    val geocoder = Geocoder(this, Locale.getDefault())
                    val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                    if (!addresses.isNullOrEmpty()) {
                        // In Indonesia, locality can sometimes be Kecamatan, and subAdminArea is Kota/Kabupaten.
                        var city = ""
                        val locality = addresses[0].locality
                        val subAdmin = addresses[0].subAdminArea
                        
                        // If subAdmin exists and contains Kota or Kabupaten, it's definitely the City.
                        if (subAdmin != null && (subAdmin.contains("Kota", ignoreCase = true) || subAdmin.contains("Kabupaten", ignoreCase = true))) {
                            city = subAdmin.replace("Kota ", "", ignoreCase = true).replace("Kabupaten ", "", ignoreCase = true)
                        } else if (locality != null && !locality.contains("Kecamatan", ignoreCase = true)) {
                            // If locality is safe (doesn't contain Kecamatan)
                            city = locality
                        } else if (addresses[0].adminArea != null) {
                            // Fallback to Province
                            city = addresses[0].adminArea
                        }

                        if (city.isNotEmpty()) {
                            binding.tvCity.text = city
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        binding.navInclude.bottomNav.menu.findItem(R.id.nav_home).isChecked = true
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
        binding.navInclude.bottomNav.menu.findItem(R.id.nav_home).isChecked = true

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
            val intent = Intent(this, PlaceholderActivity::class.java).apply { putExtra("title", "PROMO") }
            startActivity(intent)
        }
        binding.layoutMenuFood.setOnClickListener {
            val intent = Intent(this, PlaceholderActivity::class.java).apply { putExtra("title", "FOOD & DRINK") }
            startActivity(intent)
        }
        binding.layoutMenuGenre.setOnClickListener {
            val intent = Intent(this, PlaceholderActivity::class.java).apply { putExtra("title", "GENRE") }
            startActivity(intent)
        }
        binding.layoutMenuNews.setOnClickListener {
            val intent = Intent(this, PlaceholderActivity::class.java).apply { putExtra("title", "NEWS") }
            startActivity(intent)
        }

        binding.ivSearch.setOnClickListener {
            val intent = Intent(this, PlaceholderActivity::class.java).apply { putExtra("title", "SEARCH") }
            startActivity(intent)
        }
        
        binding.ivNotif.setOnClickListener {
            val intent = Intent(this, PlaceholderActivity::class.java).apply { putExtra("title", "NOTIFICATIONS") }
            startActivity(intent)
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
