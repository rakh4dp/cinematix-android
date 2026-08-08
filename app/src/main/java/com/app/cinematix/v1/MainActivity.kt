package com.app.cinematix.v1

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.cinematix.v1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNowPlaying()
        setupComingSoon()
        setupBottomNav()
        setupCategoryAndSeeAll()
    }

    override fun onResume() {
        super.onResume()
        binding.bottomNav.selectedItemId = R.id.nav_home
    }

    private fun setupNowPlaying() {
        val movies = listOf(
            Movie(
                title = "Project Hail Mary",
                rating = "8.2",
                format = "IMAX",
                genre = "Science Fiction • Adventure",
                duration = "2h 37m",
                synopsis = "Science teacher Ryland Grace wakes up on a spaceship light years from home with no recollection of who he is or how he got there. As his memory returns, he begins to uncover his mission: solve the riddle of the mysterious substance causing the sun to die out. He must call on his scientific knowledge and unorthodox ideas to save everything on Earth from extinction… but an unexpected friendship means he may not have to do it alone.",
                trailerUrl = "https://youtu.be/NKYea63tQmI?si=Ci_hcAXr_hei0TCc",
                posterUrl = "https://image.tmdb.org/t/p/w500/yihdXomYb5kTeSivtFndMy5iDmf.jpg",
                ageRating = "13+"
            ),
            Movie(
                title = "Hoppers",
                rating = "7.6",
                format = "IMAX",
                genre = "Animation • Family • Comedy",
                duration = "1h 45m",
                synopsis = "Scientists have discovered how to 'hop' human consciousness into lifelike robotic animals, allowing people to communicate with animals as animals. Animal lover Mabel seizes an opportunity to use the technology, uncovering mysteries within the animal world beyond anything she could have imagined.",
                trailerUrl = "https://youtu.be/PypDSyIRRSs?si=ZlKjRRv-Pi7pnixl",
                posterUrl = "https://image.tmdb.org/t/p/w500/xjtWQ2CL1mpmMNwuU5HeS4Iuwuu.jpg",
                ageRating = "SU"
            ),
            Movie(
                title = "The Super Mario Galaxy Movie",
                rating = "6.9",
                format = "IMAX ",
                genre = "Family • Comedy • Adventure • Fantasy • Animation",
                duration = "1h 38m",
                synopsis = "Having thwarted Bowser's previous plot to marry Princess Peach, Mario and Luigi now face a fresh threat in Bowser Jr., who is determined to liberate his father from captivity and restore the family legacy. Alongside companions new and old, the brothers travel across the stars to stop the young heir's crusade.",
                trailerUrl = "https://youtu.be/En5QZmL5R1s?si=NjjgUjfzeIfjlRyO",
                posterUrl = "https://image.tmdb.org/t/p/w500/eJGWx219ZcEMVQJhAgMiqo8tYY.jpg",
                ageRating = "SU"
            ),
            Movie(
                title = "Ready or Not 2: Here I Come",
                rating = "7.1",
                format = "4DX",
                genre = "Horror • Comedy",
                duration = "1h 48m",
                synopsis = "Moments after surviving an all-out attack from the Le Domas family, Grace discovers she’s reached the next level of the nightmarish game — and this time with her estranged sister Faith at her side. Grace has one chance to survive, keep her sister alive, and claim the High Seat of the Council that controls the world. Four rival families are hunting her for the throne, and whoever wins rules it all.",
                trailerUrl = "https://youtu.be/jczr0KCloXk?si=pridd5uEsFjd5Esz",
                posterUrl = "https://image.tmdb.org/t/p/w500/jRf89HVEtBZiSnOXXWDhZOfuTwW.jpg",
                ageRating = "21+"
            ),
            Movie(
                title = "Na Willa",
                rating = "8.7",
                format = "2D",
                genre = "Family • Drama",
                duration = "1h 58m",
                synopsis = "Willa, a six-year-old girl, believes that her little world in an alley in Surabaya is the most perfect and magical place. However, when her best friend has an accident and, one by one, her playmates begin going to school, Willa's world slowly changes and starts to feel lonelier.",
                trailerUrl = "https://youtu.be/IiZSxEETazw?si=plr6ZlPZc4nXqZ2C",
                posterUrl = "https://image.tmdb.org/t/p/w500/riEj3yUEzvom6od0zuF5NONapC2.jpg",
                ageRating = "SU"
            )
        )

        binding.rvNowPlaying.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = NowPlayingAdapter(movies)
        }
    }

    private fun setupComingSoon() {
        val movies = listOf(
            Movie(
                title = "Lee Cronin's The Mummy",
                rating = "-", format = "2D", genre = "Horror • Mystery", duration = "2h 14m",
                synopsis = "The young daughter of a journalist disappears into the desert without a trace—eight years later, the broken family is shocked when she is returned to them, as what should be a joyful reunion turns into a living nightmare.",
                trailerUrl = "https://www.youtube.com/watch?v=jMFnPMBz1AU",
                posterUrl = "https://image.tmdb.org/t/p/w500/lTQoEczVEnkuxHFEGgWYfJB98tL.jpg",
                ageRating = "17+",
                isComingSoon = true, releaseMonth = "JUL", releaseDay = "2"
            ),
            Movie(
                title = "Ghost in the Cell",
                rating = "-", format = "2D", genre = "Horror • Comedy • Thriller", duration = "1h 46m",
                synopsis = "A notorious prison, an invisible force begins killing inmates brutally, compelling enemy gangs and corrupt guards to work together as they try to survive the mounting bloodshed.",
                trailerUrl = "https://youtu.be/otL78_pk_A0?si=ar_U-b_bymRe4oVg",
                posterUrl = "https://image.tmdb.org/t/p/w500/gF6Ijrq5bixh4qemCuroRwXtbBc.jpg",
                ageRating = "21+",
                isComingSoon = true, releaseMonth = "JUL", releaseDay = "11"
            ),
            Movie(
                title = "The Devil Wears Prada 2",
                rating = "-", format = "2D", genre = "Drama • Comedy", duration = "2h",
                synopsis = "Miranda Priestly navigates her career amid the decline of traditional magazine publishing. She faces off against Emily Charlton, her one-time assistant, now a high-powered executive for a luxury group, with advertising dollars that Priestly desperately needs.",
                trailerUrl = "https://youtu.be/PMd1at7OwiE?si=0IguvlQruqUUz0PL",
                posterUrl = "https://image.tmdb.org/t/p/w500/p35IoKfBtJDNiWJMO8ZEtIMZSfW.jpg",
                ageRating = "13+",
                isComingSoon = true, releaseMonth = "JUL", releaseDay = "18"
            ),
            Movie(
                title = "Michael",
                rating = "-", format = "IMAX", genre = "Music • Drama", duration = "2h 7m",
                synopsis = "Discover the story of Michael Jackson, one of the most influential artists the world has ever known, and his life beyond the music, tracing his journey from the discovery of his extraordinary talent as the lead of the Jackson Five, to the visionary artist whose creative ambition fueled a relentless pursuit to become the biggest entertainer in the world, highlighting both his life off-stage and some of the most iconic performances from his early solo career.",
                trailerUrl = "https://youtu.be/k-YAcjaLuSI?si=Da4BX51z8UaGL3QL",
                posterUrl = "https://image.tmdb.org/t/p/w500/3Qud19bBUrrJAzy0Ilm8gRJlJXP.jpg",
                ageRating = "13+",
                isComingSoon = true, releaseMonth = "JUL", releaseDay = "25"
            )
        )

        binding.rvComingSoon.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = ComingSoonAdapter(movies)
        }
    }

    private fun setupBottomNav() {
        binding.bottomNav.selectedItemId = R.id.nav_home

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_movies -> {
                    val intent = Intent(this, MoviesActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    true
                }
                R.id.nav_cinemas -> {
                    val intent = Intent(this, CinemasActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    true
                }
                R.id.nav_tickets -> {
                    val intent = Intent(this, TicketsActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    true
                }
                R.id.nav_profile -> {
                    val intent = Intent(this, ProfileActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    true
                }
                else -> true
            }
        }
    }

    private fun setupCategoryAndSeeAll() {
        // Category Icons
        binding.layoutMenuPromo.setOnClickListener {
            Toast.makeText(this, "Promo coming soon!", Toast.LENGTH_SHORT).show()
        }
        binding.layoutMenuFood.setOnClickListener {
            Toast.makeText(this, "Food coming soon!", Toast.LENGTH_SHORT).show()
        }
        binding.layoutMenuGenre.setOnClickListener {
            Toast.makeText(this, "Genre coming soon!", Toast.LENGTH_SHORT).show()
        }
        binding.layoutMenuNews.setOnClickListener {
            Toast.makeText(this, "News coming soon!", Toast.LENGTH_SHORT).show()
        }

        // See All Links
        val toMovies = Intent(this, MoviesActivity::class.java)
        toMovies.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT

        binding.tvSeeAllNowPlaying.setOnClickListener {
            startActivity(toMovies)
        }
        binding.tvSeeAllComingSoon.setOnClickListener {
            startActivity(toMovies)
        }
    }
}