git add app/build.gradle.kts
git commit -m "build: Add dependencies for Play Services Location and UI features"

git add app/src/main/java/com/app/cinematix/v1/utils/SessionManager.kt app/src/main/java/com/app/cinematix/v1/Cinema.kt app/src/main/java/com/app/cinematix/v1/utils/DummyData.kt
git commit -m "feat(core): Add SessionManager, update Cinema model and refine DummyData"

git add app/src/main/res/drawable/bg_*.xml app/src/main/res/values/colors.xml
git commit -m "style(ui): Introduce modern rounded backgrounds, neon gradients, and colors"

git add app/src/main/res/drawable/ic_*_modern.xml app/src/main/res/drawable/ic_google.xml app/src/main/res/menu/menu_bottom_nav.xml
git commit -m "style(icons): Add line-style vector icons for bottom nav and modern UI elements"

git add app/src/main/AndroidManifest.xml app/src/main/java/com/app/cinematix/v1/MainActivity.kt app/src/main/res/layout/activity_main.xml
git commit -m "feat(home): Implement Geocoder for real-time City tracking and update layout"

git add app/src/main/java/com/app/cinematix/v1/AuthActivity.kt app/src/main/java/com/app/cinematix/v1/AuthPagerAdapter.kt app/src/main/java/com/app/cinematix/v1/LoginFragment.kt app/src/main/java/com/app/cinematix/v1/RegisterFragment.kt app/src/main/res/layout/activity_auth.xml app/src/main/res/layout/fragment_login.xml app/src/main/res/layout/fragment_register.xml
git commit -m "feat(auth): Implement Authentication flow with Login and Register fragments"

git add app/src/main/java/com/app/cinematix/v1/ProfileActivity.kt app/src/main/res/layout/activity_profile.xml
git commit -m "feat(profile): Integrate SessionManager and Auth state into Profile UI"

git add app/src/main/java/com/app/cinematix/v1/MovieScheduleFragment.kt app/src/main/res/layout/fragment_movie_schedule.xml
git commit -m "feat(schedule): Add real-time dynamic Date Picker UI and GPS distance calculation"

git add app/src/main/java/com/app/cinematix/v1/ScheduleAdapter.kt app/src/main/res/layout/item_schedule_cinema.xml
git commit -m "feat(schedule): Filter out passed times smartly when 'Today' is selected"

git add app/src/main/java/com/app/cinematix/v1/SelectScheduleActivity.kt app/src/main/res/layout/activity_select_schedule.xml
git commit -m "refactor(schedule): Remove deprecated static date header from Activity layout"

git add app/src/main/java/com/app/cinematix/v1/MoviesActivity.kt app/src/main/res/layout/activity_movies.xml app/src/main/res/layout/activity_movie_detail.xml app/src/main/res/layout/item_movie_grid.xml
git commit -m "fix(ui): Fix bottom nav flickering and minor grid layout padding issues"

git add app/src/main/java/com/app/cinematix/v1/SeatSelectionActivity.kt app/src/main/res/layout/activity_seat_selection.xml app/src/main/java/com/app/cinematix/v1/PaymentActivity.kt app/src/main/res/layout/activity_payment.xml app/src/main/java/com/app/cinematix/v1/TicketSuccessActivity.kt app/src/main/res/layout/activity_ticket_success.xml app/src/main/res/layout/item_cinema.xml
git commit -m "feat(checkout): Add Payment and Ticket Success workflow screens"

git add app/src/main/java/com/app/cinematix/v1/PlaceholderActivity.kt app/src/main/res/layout/activity_placeholder.xml
git commit -m "feat(misc): Add PlaceholderActivity for unimplemented menu categories"

git add commit_script.ps1 run-tmdb.js package.json package-lock.json
git commit -m "chore(tools): Add node TMDB scripts and helper utilities"

git add .
git commit -m "chore(cleanup): Add remaining miscellaneous IDE and structural files"
