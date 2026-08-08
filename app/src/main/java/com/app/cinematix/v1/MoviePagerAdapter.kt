package com.app.cinematix.v1

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import android.os.Bundle

class MoviePagerAdapter(
    activity: FragmentActivity,
    private val extras: Bundle?
) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> {
                val fragment = MovieDetailFragment()
                fragment.arguments = extras
                fragment
            }
            1 -> {
                val fragment = MovieScheduleFragment()
                fragment.arguments = extras
                fragment
            }
            else -> throw IllegalArgumentException("Invalid position")
        }
    }
}
