# CinemaTix

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?logo=android&logoColor=white)
![Status](https://img.shields.io/badge/status-prototype-orange)

Android movie ticket booking app built with Kotlin. Users can browse movies, pick a showtime at a nearby cinema, choose seats, and go through a simulated checkout.

## Features
- Browse now playing and coming soon movies
- View movie details, trailers, and showtimes
- Select seats with automatic total price calculation
- Detect the user's city and sort cinemas by distance
- Simulated login, registration, and checkout

## Booking Flow

```mermaid
graph TD
    A[Splash] --> B[Home / Movies]
    B --> C[Movie Detail]
    C --> D[Select Cinema and Showtime]
    D --> E[Select Seats]
    E --> F{Logged in?}
    F -->|No| G[Login / Register]
    G --> E
    F -->|Yes| H[Payment]
    H --> I[Ticket Success]
```

## Tech Stack

| Area | Technology |
|---|---|
| Language | Kotlin |
| UI | XML layouts, View Binding, Material Components |
| Navigation | Activities, Fragments, ViewPager2 |
| Lists | RecyclerView |
| Images | Glide |
| Location | Google Play Services Location, Geocoder |
| Storage | SharedPreferences (login session) |

## Project Structure

```text
app/src/main/
├── java/com/app/cinematix/v1/
│   ├── *Activity.kt      # Screens
│   ├── *Fragment.kt      # Tabs and sub-screens
│   ├── *Adapter.kt       # RecyclerView and pager adapters
│   └── utils/            # Dummy data and session manager
└── res/                  # Layouts, drawables, and other resources
```

## Getting Started
1. Clone the repository:
   ```bash
   git clone https://github.com/rakh4dp/cinematix-android.git
   ```
2. Open the project in Android Studio (JDK 17, Android SDK 36).
3. Run it on an emulator or device with Android 7.0 (API 24) or higher.
4. Allow location access to see cinemas sorted by distance.

## Current Limitations
- Movie and cinema data are hardcoded
- Login does not verify passwords
- Payment is not connected to a real gateway
- My Tickets, Promo, Food & Drink, Search, and other menus are not finished yet

## Roadmap
- [ ] Connect to a movie API and backend
- [ ] Add real authentication
- [ ] Store and display purchased tickets

## Author
**Rakha Dwi Prayoga**: [GitHub](https://github.com/rakh4dp) · [Portfolio](https://rakhadp.vercel.app/)
