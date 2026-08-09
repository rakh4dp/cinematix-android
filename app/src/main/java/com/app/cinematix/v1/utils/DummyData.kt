package com.app.cinematix.v1.utils

import com.app.cinematix.v1.Movie
import com.app.cinematix.v1.Cinema

object DummyData {
    val nowPlayingMovies = listOf(
        Movie(
            title = "Spider-Man: Brand New Day",
            rating = "8.5",
            format = "IMAX",
            genre = "Action • Adventure",
            duration = "2h 20m",
            synopsis = "A brand new chapter in the Spider-Man saga.",
            trailerUrl = "https://youtu.be/123",
            posterUrl = "https://image.tmdb.org/t/p/w500/iPOn6DinuVyLY17YM9mKuPofV08.jpg",
            ageRating = "13+"
        ),
        Movie(
            title = "Toy Story 5",
            rating = "7.4",
            format = "IMAX",
            genre = "Animation • Family • Comedy",
            duration = "1h 45m",
            synopsis = "When Bonnie receives a Lilypad tablet as a gift and becomes obsessed, Buzz, Woody, Jessie and the rest of the gang's jobs become exponentially harder when they have to go head to head with the all-new threat to playtime.",
            trailerUrl = "https://youtu.be/123",
            posterUrl = "https://image.tmdb.org/t/p/w500/sfQtVlIHljToOwYjhe21KPGzZWK.jpg",
            ageRating = "SU"
        ),
        Movie(
            title = "The Death of Robin Hood",
            rating = "6.5",
            format = "IMAX ",
            genre = "Action • Adventure • Drama",
            duration = "2h 5m",
            synopsis = "Grappling with his past after a life of crime and murder, Robin Hood finds himself gravely injured after a battle he thought would be his last. In the hands of a mysterious woman, he is offered a chance at salvation.",
            trailerUrl = "https://youtu.be/123",
            posterUrl = "https://image.tmdb.org/t/p/w500/92Tsfx7SFafOqWsotvrlJbHyehd.jpg",
            ageRating = "17+"
        ),
        Movie(
            title = "Supergirl",
            rating = "7.8",
            format = "4DX",
            genre = "Action • Sci-Fi",
            duration = "2h 10m",
            synopsis = "Supergirl takes on a new threat.",
            trailerUrl = "https://youtu.be/123",
            posterUrl = "https://image.tmdb.org/t/p/w500/1QCWdqzTfh2x9UylVpspIU6QTuM.jpg",
            ageRating = "13+"
        ),
        Movie(
            title = "Moana",
            rating = "6.0",
            format = "2D",
            genre = "Adventure • Family",
            duration = "1h 50m",
            synopsis = "Teenage Moana answers the Ocean's call and, for the first time, voyages beyond the reef of her island of Motunui with infamous demigod Maui on an unforgettable journey.",
            trailerUrl = "https://youtu.be/123",
            posterUrl = "https://image.tmdb.org/t/p/w500/zKVgiv5qHCvCLT4A2ymJi5QeXDH.jpg",
            ageRating = "SU"
        )
    )

    val comingSoonMovies = listOf(
        Movie(
            title = "Avengers: Secret Wars",
            rating = "-",
            format = "2D",
            genre = "Action • Sci-Fi",
            duration = "2h 30m",
            synopsis = "An upcoming film in Phase Six of the Marvel Cinematic Universe (MCU) and the finale of The Multiverse Saga.",
            trailerUrl = "https://www.youtube.com/watch?v=jMFnPMBz1AU",
            posterUrl = "https://image.tmdb.org/t/p/w500/f0YBuh4hyiAheXhh4JnJWoKi9g5.jpg",
            ageRating = "13+",
            isComingSoon = true, releaseMonth = "SEP", releaseDay = "15"
        ),
        Movie(
            title = "Spider-Man: Beyond the Spider-Verse",
            rating = "-",
            format = "2D",
            genre = "Animation • Action • Adventure",
            duration = "2h 15m",
            synopsis = "Hunted by Miguel O'Hara's Spider Society and betrayed by his friends, Miles finds himself in the darkest corners of the Spider-Verse in search of a way home.",
            trailerUrl = "https://youtu.be/otL78_pk_A0",
            posterUrl = "https://image.tmdb.org/t/p/w500/9KAe39xqyZnv9J4W3DRGdQqX82h.jpg",
            ageRating = "SU",
            isComingSoon = true, releaseMonth = "JUN", releaseDay = "17"
        ),
        Movie(
            title = "Shrek 5",
            rating = "-",
            format = "IMAX",
            genre = "Animation • Comedy • Family",
            duration = "1h 40m",
            synopsis = "Shrek and Donkey team up for another whirlwind, big-city adventure, this time in the magical city of Further Further Away.",
            trailerUrl = "https://youtu.be/12345",
            posterUrl = "https://image.tmdb.org/t/p/w500/zVGvsXptUWd1PgptipLNoIQYytW.jpg",
            ageRating = "SU",
            isComingSoon = true, releaseMonth = "JUN", releaseDay = "30"
        ),
        Movie(
            title = "The Batman: Part II",
            rating = "-",
            format = "IMAX",
            genre = "Crime • Drama • Action",
            duration = "2h 40m",
            synopsis = "Sequel to the 2022 film The Batman.",
            trailerUrl = "https://youtu.be/123456",
            posterUrl = "https://image.tmdb.org/t/p/w500/caeBJHLNld1h14uvcLvzyHf3Rlk.jpg",
            ageRating = "17+",
            isComingSoon = true, releaseMonth = "FEB", releaseDay = "17"
        )
    )

    val cinemas = listOf(
        Cinema("CGV Grand Indonesia", "Grand Indonesia Shopping Town, Jakarta Pusat", "https://maps.google.com/?q=CGV+Grand+Indonesia", lat = -6.1950, lng = 106.8200),
        Cinema("CGV Cinemas Blitz Megaplex", "Paris Van Java Mall, Bandung", "https://maps.google.com/?q=CGV+Paris+Van+Java", lat = -6.8895, lng = 107.5958),
        Cinema("XXI Plaza Senayan", "Plaza Senayan, Jl. Asia Afrika, Jakarta Pusat", "https://maps.google.com/?q=XXI+Plaza+Senayan", lat = -6.2250, lng = 106.7980),
        Cinema("XXI Summarecon Mal Serpong", "Summarecon Mal Serpong, Tangerang", "https://maps.google.com/?q=XXI+Summarecon+Serpong", lat = -6.2403, lng = 106.6285),
        Cinema("Cinepolis Lippo Mall Puri", "Lippo Mall Puri, Jakarta Barat", "https://maps.google.com/?q=Cinepolis+Lippo+Mall+Puri", lat = -6.1887, lng = 106.7383),
        Cinema("Cinepolis Mall of Indonesia", "Mall of Indonesia, Kelapa Gading, Jakarta Utara", "https://maps.google.com/?q=Cinepolis+Mall+of+Indonesia", lat = -6.1500, lng = 106.8900),
        Cinema("IMAX Gandaria City", "Gandaria City Mall, Jakarta Selatan", "https://maps.google.com/?q=IMAX+Gandaria+City", lat = -6.2435, lng = 106.7836),
        Cinema("Platinum Cineplex Bekasi", "Bekasi Square, Kota Bekasi", "https://maps.google.com/?q=Platinum+Cineplex+Bekasi", lat = -6.2520, lng = 106.9930)
    )
}
