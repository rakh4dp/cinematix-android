package com.app.cinematix.v1

data class Cinema(
    val name: String,
    val address: String,
    val mapsUrl: String  // link Google Maps untuk intent
)