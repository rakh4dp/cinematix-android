
git add app/src/main/res/layout/layout_bottom_nav.xml app/src/main/res/drawable/bg_bottom_nav_premium.xml app/src/main/res/drawable/bg_bottom_nav_rounded.xml app/src/main/res/menu/menu_bottom_nav.xml app/src/main/res/values/themes.xml
git commit -m "feat(ui): implement custom bottom navigation layout and styling"

git add app/src/main/java/com/app/cinematix/v1/MainActivity.kt app/src/main/java/com/app/cinematix/v1/MoviesActivity.kt app/src/main/java/com/app/cinematix/v1/CinemasActivity.kt app/src/main/java/com/app/cinematix/v1/TicketsActivity.kt app/src/main/java/com/app/cinematix/v1/ProfileActivity.kt
git commit -m "feat(navigation): improve activity transition animations"

git add app/src/main/res/layout/activity_main.xml app/src/main/res/layout/activity_movies.xml app/src/main/res/layout/activity_cinemas.xml app/src/main/res/layout/activity_tickets.xml app/src/main/res/layout/activity_profile.xml
git commit -m "style(layout): update main activity layouts for new bottom navigation"

git add app/src/main/res/drawable/bg_glass_card.xml app/src/main/res/drawable/bg_glass_chip.xml app/src/main/res/drawable/ic_movie.xml
git commit -m "feat(ui): add glassmorphism style drawables and chips"

git add app/src/main/res/layout/item_movie_now_playing.xml app/src/main/res/layout/item_movie_coming_soon.xml app/src/main/res/layout/item_movie_grid.xml app/src/main/java/com/app/cinematix/v1/AllMoviesAdapter.kt
git commit -m "feat(ui): update movie card items and hide ratings for upcoming movies"

git add app/src/main/java/com/app/cinematix/v1/MovieDetailActivity.kt app/src/main/res/layout/activity_movie_detail.xml app/src/main/java/com/app/cinematix/v1/MovieDetailFragment.kt app/src/main/res/layout/fragment_movie_detail.xml app/src/main/java/com/app/cinematix/v1/MoviePagerAdapter.kt
git commit -m "feat(detail): implement ViewPager and fragments for movie details"

git add app/src/main/java/com/app/cinematix/v1/MovieScheduleFragment.kt app/src/main/res/layout/fragment_movie_schedule.xml app/src/main/res/layout/activity_select_schedule.xml app/src/main/res/layout/item_schedule_cinema.xml app/src/main/res/drawable/bg_date_active.xml app/src/main/res/drawable/bg_date_inactive.xml
git commit -m "feat(schedule): update schedule UI with rounded date cards"

git add app/src/main/java/com/app/cinematix/v1/utils/DummyData.kt
git commit -m "chore(data): update dummy data with real TMDB movie entries"

