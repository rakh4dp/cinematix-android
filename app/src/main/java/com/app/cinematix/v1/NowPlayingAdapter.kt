package com.app.cinematix.v1

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.button.MaterialButton

class NowPlayingAdapter(private val movies: List<Movie>) :
    RecyclerView.Adapter<NowPlayingAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivPoster: ImageView = view.findViewById(R.id.ivPoster)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
        val tvFormat: TextView = view.findViewById(R.id.tvFormat)
        val tvAgeRating: TextView = view.findViewById(R.id.tvAgeRating)
        val btnBuyTicket: MaterialButton = view.findViewById(R.id.btnBuyTicket)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie_now_playing, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val movie = movies[position]

        holder.tvTitle.text = movie.title
        holder.tvRating.text = movie.rating
        holder.tvFormat.text = movie.format
        holder.tvAgeRating.text = movie.ageRating

        // Load poster pakai Glide
        Glide.with(holder.itemView.context)
            .load(movie.posterUrl)
            .placeholder(R.color.bg_card)
            .error(R.color.bg_card_light)
            .centerCrop()
            .into(holder.ivPoster)

        // Klik BUY TICKET → buka MovieDetailActivity
        holder.btnBuyTicket.setOnClickListener {
            openDetail(holder, movie)
        }

        // Klik poster → juga buka MovieDetailActivity
        holder.ivPoster.setOnClickListener {
            openDetail(holder, movie)
        }
    }

    private fun openDetail(holder: ViewHolder, movie: Movie) {
        val intent = Intent(holder.itemView.context, MovieDetailActivity::class.java)
        intent.putExtra("title", movie.title)
        intent.putExtra("rating", movie.rating)
        intent.putExtra("format", movie.format)
        intent.putExtra("genre", movie.genre)
        intent.putExtra("duration", movie.duration)
        intent.putExtra("synopsis", movie.synopsis)
        intent.putExtra("trailerUrl", movie.trailerUrl)
        intent.putExtra("posterUrl", movie.posterUrl)
        intent.putExtra("ageRating", movie.ageRating)
        holder.itemView.context.startActivity(intent)
    }

    override fun getItemCount() = movies.size
}