package com.app.cinematix.v1

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)

        val ivBack = findViewById<ImageView>(R.id.ivBackAuth)
        ivBack.setOnClickListener { finish() }

        val tabLayout = findViewById<TabLayout>(R.id.tabLayoutAuth)
        val viewPager = findViewById<ViewPager2>(R.id.viewPagerAuth)

        viewPager.adapter = AuthPagerAdapter(this)

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = if (position == 0) "Login" else "Register"
        }.attach()
    }
}
