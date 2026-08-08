package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.cinematix.v1.utils.DummyData

class MovieScheduleFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_movie_schedule, container, false)
        val rvScheduleCinemas = view.findViewById<RecyclerView>(R.id.rvScheduleCinemas)

        val movieTitle = arguments?.getString("title") ?: "Movie Title"

        val adapter = ScheduleAdapter(DummyData.cinemas) { time, cinema ->
            val intent = Intent(requireContext(), SeatSelectionActivity::class.java)
            intent.putExtra("title", movieTitle)
            intent.putExtra("time", time)
            intent.putExtra("cinema", cinema)
            startActivity(intent)
        }
        
        rvScheduleCinemas.layoutManager = LinearLayoutManager(requireContext())
        rvScheduleCinemas.adapter = adapter
        
        return view
    }

    companion object {
        fun newInstance(title: String): MovieScheduleFragment {
            val fragment = MovieScheduleFragment()
            val args = Bundle()
            args.putString("title", title)
            fragment.arguments = args
            return fragment
        }
    }
}
