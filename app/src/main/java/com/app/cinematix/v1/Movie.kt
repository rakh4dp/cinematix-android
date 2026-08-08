package com.app.cinematix.v1

data class Movie(
    val title: String,
    val rating: String,
    val format: String,
    val genre: String,
    val duration: String,
    val synopsis: String,
    val trailerUrl: String,
    val posterUrl: String,
    val ageRating: String = "13+",
    val isComingSoon: Boolean = false,
    val releaseMonth: String = "",
    val releaseDay: String = ""
)