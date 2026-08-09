package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.app.cinematix.v1.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNav()
    }

    override fun onResume() {
        super.onResume()
        binding.navInclude.bottomNav.menu.findItem(R.id.nav_profile).isChecked = true
        updateProfileUI()
    }

    private fun updateProfileUI() {
        val session = com.app.cinematix.v1.utils.SessionManager(this)
        
        if (session.isLoggedIn) {
            binding.layoutAuthenticated.visibility = View.VISIBLE
            binding.layoutUnauthenticated.visibility = View.GONE
            
            binding.tvUserName.text = session.userName
            binding.tvUserEmail.text = "${session.userName?.lowercase()?.replace(" ", "")}@email.com"
            
            binding.tvLogout.setOnClickListener {
                session.logout()
                updateProfileUI()
            }
        } else {
            binding.layoutAuthenticated.visibility = View.GONE
            binding.layoutUnauthenticated.visibility = View.VISIBLE
            
            binding.btnLoginRegister.setOnClickListener {
                val intent = Intent(this, AuthActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun setupBottomNav() {
        binding.navInclude.bottomNav.menu.findItem(R.id.nav_profile).isChecked = true
        binding.navInclude.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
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
                R.id.nav_profile -> true
                else -> true
            }
        }
    }
}
