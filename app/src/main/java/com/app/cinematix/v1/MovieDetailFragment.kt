package com.app.cinematix.v1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class MovieDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_movie_detail, container, false)
        
        val title = arguments?.getString("title") ?: "Movie Title"
        val format = arguments?.getString("format") ?: "IMAX"
        val genre = arguments?.getString("genre") ?: "Genre"
        val duration = arguments?.getString("duration") ?: "2h"
        val synopsis = arguments?.getString("synopsis") ?: "Synopsis"
        val ageRating = arguments?.getString("ageRating") ?: "13+"
        val trailerUrl = arguments?.getString("trailerUrl") ?: ""
        
        view.findViewById<TextView>(R.id.tvDetailTitle).text = title
        view.findViewById<TextView>(R.id.tvDetailFormat).text = format
        view.findViewById<TextView>(R.id.tvDetailAgeRating).text = ageRating
        view.findViewById<TextView>(R.id.tvDetailGenre).text = genre
        view.findViewById<TextView>(R.id.tvDetailDuration).text = duration
        view.findViewById<TextView>(R.id.tvDetailSynopsis).text = synopsis
        
        view.findViewById<MaterialButton>(R.id.btnWatchTrailer).setOnClickListener {
            if (trailerUrl.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(trailerUrl))
                startActivity(intent)
            }
        }
        
        return view
    }
}
