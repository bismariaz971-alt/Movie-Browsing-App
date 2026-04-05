# 🎬 Movie Browsing App

A fully functional Android movie discovery app built with **Java** and **MVVM architecture**. Browse trending and popular movies, search for any title, and save your favorites to a personal watchlist — all powered by the TMDB API.

---

## 📱 Screenshots

> _Add your app screenshots here_

---

## ✨ Features

- 🏠 **Home Screen** — Browse Trending and Popular movies in a Netflix-style layout
- 🔍 **Search** — Real-time movie search with live results as you type
- 🎬 **Movie Detail** — Full movie info with backdrop, poster, genres, rating, and overview
- 📌 **Watchlist** — Save movies locally with Room database, swipe to remove
- 🌙 **Dark Theme** — Professional dark UI throughout

---

## 🏗️ Architecture

This app follows **MVVM (Model-View-ViewModel)** architecture with a Repository pattern.

```
UI Layer (Fragments)
        ↓ observes
ViewModel Layer
        ↓ requests data
Repository Layer
      ↙         ↘
Retrofit        Room DB
(Remote)        (Local)
      ↘         ↙
     Data Models
```

### Why MVVM?
- **Separation of concerns** — each layer has one job
- **Testability** — ViewModels can be tested independently
- **Lifecycle awareness** — ViewModels survive screen rotation
- **Single source of truth** — Repository decides where data comes from

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Java** | Primary language |
| **MVVM + Repository** | Architecture pattern |
| **Retrofit 2** | REST API calls to TMDB |
| **Gson** | JSON to Java object conversion |
| **Glide** | Image loading and caching |
| **Room** | Local database for Watchlist |
| **LiveData** | Observable data for UI updates |
| **ViewModel** | UI-related data holder |
| **Navigation Component** | Fragment navigation |
| **BottomNavigationView** | Tab-based navigation |
| **Parcelable** | Passing Movie objects between fragments |
| **ItemTouchHelper** | Swipe to delete in Watchlist |

---

## 📂 Project Structure

```
app/
├── data/
│   ├── model/
│   │   ├── Movie.java              # Data model (Room Entity + Parcelable)
│   │   └── MovieResponse.java      # API response wrapper
│   ├── network/
│   │   ├── ApiService.java         # Retrofit endpoints
│   │   └── RetrofitInstance.java   # Retrofit singleton
│   ├── database/
│   │   ├── MovieDao.java           # Room DAO
│   │   └── MovieDatabase.java      # Room Database singleton
│   └── repository/
│       └── MovieRepository.java    # Single source of truth
│
├── ui/
│   ├── home/
│   │   ├── HomeFragment.java
│   │   └── HomeViewModel.java
│   ├── search/
│   │   ├── SearchFragment.java
│   │   └── SearchViewModel.java
│   ├── detail/
│   │   ├── DetailFragment.java
│   │   └── DetailViewModel.java
│   └── watchlist/
│       ├── WatchlistFragment.java
│       └── WatchListViewModel.java
│
├── adapter/
│   ├── PopularMovieAdapter.java    # Vertical list (reused in Search + Watchlist)
│   └── TrendingMoviesAdapter.java  # Horizontal list
│
└── MainActivity.java               # BottomNav + NavController host
```

---

## 🔌 API

This app uses the **TMDB (The Movie Database) API**.

- Base URL: `https://api.themoviedb.org/3/`
- Image Base URL: `https://image.tmdb.org/t/p/w500`

### Endpoints Used

| Endpoint | Purpose |
|---|---|
| `trending/movie/week` | Fetch trending movies |
| `movie/popular` | Fetch popular movies |
| `search/movie?query=` | Search movies by title |

### Setup
1. Create a free account at [themoviedb.org](https://www.themoviedb.org)
2. Get your API key from account settings
3. Add it to `MovieRepository.java`:
```java
private static final String API_KEY = "your_api_key_here";
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- Android SDK 24+
- TMDB API key

### Installation
1. Clone the repository
```bash
git clone https://github.com/yourusername/MovieBrowsingApp.git
```
2. Open in Android Studio
3. Add your TMDB API key in `MovieRepository.java`
4. Build and run on emulator or physical device

---

## 📦 Dependencies

```groovy
// Retrofit
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// Glide
implementation("com.github.bumptech.glide:glide:4.15.1")
annotationProcessor("com.github.bumptech.glide:compiler:4.15.1")

// Room
implementation("androidx.room:room-runtime:2.5.2")
annotationProcessor("androidx.room:room-compiler:2.5.2")

// Navigation
implementation("androidx.navigation:navigation-fragment:2.7.3")
implementation("androidx.navigation:navigation-ui:2.7.3")

// Lifecycle
implementation("androidx.lifecycle:lifecycle-viewmodel:2.6.2")
implementation("androidx.lifecycle:lifecycle-livedata:2.6.2")
```

---

## 🐛 Problems & Solutions

A log of real bugs encountered during development and how they were solved.

---

### Problem 1 — App crashes immediately on launch
**Error:**
```
IllegalStateException: Activity does not have a NavController set on [id]
```
**Cause:**
`Navigation.findNavController()` was called in `MainActivity.onCreate()` before the `NavHostFragment` had finished attaching, so the NavController wasn't ready yet.

**Solution:**
Get the NavController directly from the `NavHostFragment` instance instead:
```java
NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
        .findFragmentById(R.id.nav_host_fragment);
navController = navHostFragment.getNavController();
```

**Lesson:** Always get `NavController` from the `NavHostFragment` directly, not from `Navigation.findNavController()` in Activity.

---

### Problem 2 — App crashes when tapping a movie card
**Error:**
```
IllegalArgumentException: Navigation action action_home_to_detail 
cannot be found from current destination DetailFragment
```
**Cause:**
The click listener on movie cards was still active after navigating to `DetailFragment`. Tapping another card tried to use `action_home_to_detail` from `DetailFragment`, but that action doesn't exist there.

**Solution:**
Check the current destination before navigating:
```java
if(NavHostFragment.findNavController(this)
        .getCurrentDestination().getId() == R.id.home) {
    // navigate
}
```

**Lesson:** Navigation actions are destination-specific. Always verify you're on the correct screen before navigating.

---

### Problem 3 — App crashes when adding movie to Watchlist twice
**Error:**
```
SQLiteConstraintException: UNIQUE constraint failed: MovieEntry.id
```
**Cause:**
Room's `@Insert` by default rejects duplicate primary keys. Adding the same movie twice violated the UNIQUE constraint on the `id` field.

**Solution:**
Add conflict strategy to the `@Insert` annotation in `MovieDao.java`:
```java
@Insert(onConflict = OnConflictStrategy.REPLACE)
void insert(Movie movie);
```

**Lesson:** Always define an `onConflict` strategy for Room inserts to handle duplicate entries gracefully.

---

### Problem 4 — Search returns no results, shows nothing
**Error:**
```
Response failed: 404
```
**Cause:**
A typo in `ApiService.java` — the search endpoint was written as `seachmenu/movie` instead of `search/movie`. The TMDB server couldn't find the endpoint and returned 404.

**Solution:**
Log the full request URL to identify the exact problem:
```java
Log.d("SearchVM", "URL: " + call.request().url());
```
The log revealed:
```
https://api.themoviedb.org/3/seachmenu/movie?...
```
Fixed by correcting the typo in `ApiService.java`:
```java
@GET("search/movie")  // was "seachmenu/movie"
```

**Lesson:** When an API call fails with 404, always log the full URL. It immediately reveals URL typos and wrong endpoints.

---

## 🧠 What This Project Solidified

Building this app from scratch — without copying code — solidified the following core Android concepts:

| Concept | How It Was Applied |
|---|---|
| **MVVM Architecture** | Every screen has its own Fragment, ViewModel and Repository. Fragment only observes, never fetches data directly |
| **Retrofit** | Built `ApiService` interface with `@GET`, `@Query` annotations. Used `RetrofitInstance` singleton to make real HTTP calls to TMDB API |
| **Room Database** | Implemented `@Entity`, `@Dao`, `@Database` to persist Watchlist movies locally on device |
| **Singleton Pattern** | Applied in both `RetrofitInstance` and `MovieDatabase` to ensure only one instance exists throughout the app lifecycle |
| **Interface & Callbacks** | Created `OnMovieClickListener` interface in adapters to communicate click events back to fragments cleanly |
| **Parcelable** | Implemented `Parcelable` on `Movie.java` to pass movie objects safely between fragments via Navigation Bundle |
| **Navigation Component** | Set up `nav_graph.xml` with actions, used `NavController` for fragment switching, linked `BottomNavigationView` with `NavigationUI` |
| **LiveData & Observers** | ViewModels expose `LiveData`, Fragments observe it — UI updates automatically when data changes without manual refresh |
| **RecyclerView & Adapters** | Built two custom adapters with `ViewHolder` pattern, `OnClickListener` interface, and `setMovies()` for dynamic updates |

> 💡 This project was built **step by step without copy-pasting** — every line was written, understood, debugged and corrected manually. That process is what turned concepts into real skills.

---

## 🎓 Key Learnings

- **MVVM** separates UI, logic, and data cleanly — each layer has one responsibility
- **Repository pattern** means ViewModel never knows if data comes from API or database
- **Room + LiveData** is reactive — UI updates automatically when database changes
- **Parcelable** is the Android way to pass complex objects between screens
- **Always read crash logs bottom-up** — the root cause is at the bottom
- **Log the full URL** when API calls fail — saves hours of debugging

---

## 👨‍💻 Author

Built as a learning project to master Android MVVM architecture in Java.

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
