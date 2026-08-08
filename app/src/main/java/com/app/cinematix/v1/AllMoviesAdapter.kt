package com.app.cinematix.v1

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AllMoviesAdapter(private val movies: List<Movie>) :
    RecyclerView.Adapter<AllMoviesAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivPoster: ImageView = view.findViewById(R.id.ivPosterGrid)
        val tvTitle: TextView = view.findViewById(R.id.tvTitleGrid)
        val tvRating: TextView = view.findViewById(R.id.tvRatingGrid)
        val layoutRatingBadge: View = view.findViewById(R.id.layoutRatingGrid)
        val tvAgeRating: TextView = view.findViewById(R.id.tvAgeRatingGrid)
        val tvDuration: TextView = view.findViewById(R.id.tvDurationGrid)
        val tvGenre: TextView = view.findViewById(R.id.tvGenreGrid)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie_grid, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val movie = movies[position]

        holder.tvTitle.text = movie.title
        holder.tvRating.text = movie.rating
        holder.tvAgeRating.text = movie.ageRating
        holder.tvDuration.text = movie.duration
        holder.tvGenre.text = movie.genre

        if (movie.rating == "-") {
            holder.layoutRatingBadge.visibility = View.GONE
        } else {
            holder.layoutRatingBadge.visibility = View.VISIBLE
        }

        Glide.with(holder.itemView.context)
            .load(movie.posterUrl)
            .placeholder(R.color.bg_card)
            .error(R.color.bg_card_light)
            .centerCrop()
            .into(holder.ivPoster)

        holder.itemView.setOnClickListener {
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
