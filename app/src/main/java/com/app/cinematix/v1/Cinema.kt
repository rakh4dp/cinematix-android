package com.app.cinematix.v1

data class Cinema(
    val name: String,
    val address: String,
    val mapsUrl: String,
    var distance: Double = 0.0,
    var distanceText: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0
)