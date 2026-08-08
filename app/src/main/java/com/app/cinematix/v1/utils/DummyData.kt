package com.app.cinematix.v1.utils

import com.app.cinematix.v1.Movie
import com.app.cinematix.v1.Cinema

object DummyData {
    val nowPlayingMovies = listOf(
        Movie(
            title = "Project Hail Mary",
            rating = "8.2",
            format = "IMAX",
            genre = "Science Fiction • Adventure",
            duration = "2h 37m",
            synopsis = "Science teacher Ryland Grace wakes up on a spaceship light years from home with no recollection of who he is or how he got there. As his memory returns, he begins to uncover his mission: solve the riddle of the mysterious substance causing the sun to die out.",
            trailerUrl = "https://youtu.be/NKYea63tQmI",
            posterUrl = "https://image.tmdb.org/t/p/w500/yihdXomYb5kTeSivtFndMy5iDmf.jpg",
            ageRating = "13+"
        ),
        Movie(
            title = "Hoppers",
            rating = "7.6",
            format = "IMAX",
            genre = "Animation • Family • Comedy",
            duration = "1h 45m",
            synopsis = "Scientists have discovered how to 'hop' human consciousness into lifelike robotic animals.",
            trailerUrl = "https://youtu.be/PypDSyIRRSs",
            posterUrl = "https://image.tmdb.org/t/p/w500/xjtWQ2CL1mpmMNwuU5HeS4Iuwuu.jpg",
            ageRating = "SU"
        ),
        Movie(
            title = "The Super Mario Galaxy Movie",
            rating = "6.9",
            format = "IMAX ",
            genre = "Family • Comedy • Adventure • Fantasy • Animation",
            duration = "1h 38m",
            synopsis = "Mario and Luigi now face a fresh threat in Bowser Jr.",
            trailerUrl = "https://youtu.be/En5QZmL5R1s",
            posterUrl = "https://image.tmdb.org/t/p/w500/eJGWx219ZcEMVQJhAgMiqo8tYY.jpg",
            ageRating = "SU"
        ),
        Movie(
            title = "Ready or Not 2: Here I Come",
            rating = "7.1",
            format = "4DX",
            genre = "Horror • Comedy",
            duration = "1h 48m",
            synopsis = "Moments after surviving an all-out attack from the Le Domas family, Grace discovers she’s reached the next level of the nightmarish game.",
            trailerUrl = "https://youtu.be/jczr0KCloXk",
            posterUrl = "https://image.tmdb.org/t/p/w500/jRf89HVEtBZiSnOXXWDhZOfuTwW.jpg",
            ageRating = "21+"
        ),
        Movie(
            title = "Na Willa",
            rating = "8.7",
            format = "2D",
            genre = "Family • Drama",
            duration = "1h 58m",
            synopsis = "Willa, a six-year-old girl, believes that her little world in an alley in Surabaya is the most perfect and magical place.",
            trailerUrl = "https://youtu.be/IiZSxEETazw",
            posterUrl = "https://image.tmdb.org/t/p/w500/riEj3yUEzvom6od0zuF5NONapC2.jpg",
            ageRating = "SU"
        )
    )

    val cinemas = listOf(
        Cinema("CGV Grand Indonesia", "Grand Indonesia Shopping Town, Jakarta Pusat", "https://maps.google.com/?q=CGV+Grand+Indonesia"),
        Cinema("CGV Cinemas Blitz Megaplex", "Paris Van Java Mall, Bandung", "https://maps.google.com/?q=CGV+Paris+Van+Java"),
        Cinema("XXI Plaza Senayan", "Plaza Senayan, Jl. Asia Afrika, Jakarta Pusat", "https://maps.google.com/?q=XXI+Plaza+Senayan"),
        Cinema("XXI Summarecon Mal Serpong", "Summarecon Mal Serpong, Tangerang", "https://maps.google.com/?q=XXI+Summarecon+Serpong"),
        Cinema("Cinepolis Lippo Mall Puri", "Lippo Mall Puri, Jakarta Barat", "https://maps.google.com/?q=Cinepolis+Lippo+Mall+Puri"),
        Cinema("Cinepolis Mall of Indonesia", "Mall of Indonesia, Kelapa Gading, Jakarta Utara", "https://maps.google.com/?q=Cinepolis+Mall+of+Indonesia"),
        Cinema("IMAX Gandaria City", "Gandaria City Mall, Jakarta Selatan", "https://maps.google.com/?q=IMAX+Gandaria+City"),
        Cinema("Platinum Cineplex Bekasi", "Bekasi Square, Kota Bekasi", "https://maps.google.com/?q=Platinum+Cineplex+Bekasi")
    )
}
