package com.app.cinematix.v1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.app.cinematix.v1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val homeFragment = HomeFragment()
    private val moviesFragment = MoviesFragment()
    private val cinemasFragment = CinemasFragment()
    private val ticketsFragment = TicketsFragment()
    private val profileFragment = ProfileFragment()

    private var activeFragment: Fragment = homeFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNav()

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction().apply {
                add(R.id.nav_host_fragment, profileFragment, "profile").hide(profileFragment)
                add(R.id.nav_host_fragment, ticketsFragment, "tickets").hide(ticketsFragment)
                add(R.id.nav_host_fragment, cinemasFragment, "cinemas").hide(cinemasFragment)
                add(R.id.nav_host_fragment, moviesFragment, "movies").hide(moviesFragment)
                add(R.id.nav_host_fragment, homeFragment, "home")
            }.commit()
            
            binding.navInclude.bottomNav.selectedItemId = R.id.nav_home
        }
    }

    private fun setupBottomNav() {
        binding.navInclude.bottomNav.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_home -> homeFragment
                R.id.nav_movies -> moviesFragment
                R.id.nav_cinemas -> cinemasFragment
                R.id.nav_tickets -> ticketsFragment
                R.id.nav_profile -> profileFragment
                else -> homeFragment
            }
            
            if (fragment != activeFragment) {
                supportFragmentManager.beginTransaction()
                    .hide(activeFragment)
                    .show(fragment)
                    .commit()
                activeFragment = fragment
            }
            
            true
        }
    }

    // Dipanggil oleh HomeFragment saat menekan "See All"
    fun navigateToMovies(movieType: String) {
        moviesFragment.setMovieType(movieType)
        binding.navInclude.bottomNav.selectedItemId = R.id.nav_movies
    }

    // Dipanggil oleh MoviesFragment saat menekan tombol "Back"
    fun navigateToHome() {
        binding.navInclude.bottomNav.selectedItemId = R.id.nav_home
    }
}
