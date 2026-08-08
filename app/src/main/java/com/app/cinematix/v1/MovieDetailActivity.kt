package com.app.cinematix.v1

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.app.cinematix.v1.databinding.ActivityMovieDetailBinding
import com.bumptech.glide.Glide
import com.google.android.material.tabs.TabLayoutMediator

class MovieDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovieDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovieDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val rating = intent.getStringExtra("rating") ?: ""
        val posterUrl = intent.getStringExtra("posterUrl") ?: ""

        if (rating.isEmpty() || rating == "-") {
            binding.llDetailRating.visibility = View.GONE
        } else {
            binding.llDetailRating.visibility = View.VISIBLE
            binding.tvDetailRating.text = rating
        }

        Glide.with(this)
            .load(posterUrl)
            .placeholder(R.color.bg_card)
            .error(R.color.bg_card_light)
            .centerCrop()
            .into(binding.ivDetailPoster)

        binding.ivBack.setOnClickListener {
            finish()
        }

        // Setup ViewPager and TabLayout
        val pagerAdapter = MoviePagerAdapter(this, intent.extras)
        binding.viewPager.adapter = pagerAdapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "About Movie"
                1 -> "Schedules"
                else -> ""
            }
        }.attach()
    }
}