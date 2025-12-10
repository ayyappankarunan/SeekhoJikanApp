# SeekhoJikan - Anime Discovery App

A modern Android application for discovering and exploring anime using the Jikan API, built with Jetpack Compose and following clean architecture principles.

## Features

- **Anime List**: Browse top-rated anime with beautiful poster cards
- **Search**: Find anime by title with real-time search
- **Anime Details**: Comprehensive information including synopsis, ratings, episodes, and more
- **Floating Video Player**: Watch anime trailers in a draggable overlay that stays on top
- **Offline Support**: Cached data for seamless offline browsing
- **Pull-to-Refresh**: Easy content updates with swipe gesture

## Tech Stack

- **Jetpack Compose** - Modern declarative UI toolkit
- **Material Design 3** - Latest design system
- **MVVM Pattern** - Model-View-ViewModel architecture
- **Hilt** - Dependency injection framework
- **Clean Architecture** - Separation of concerns
- **Retrofit** - HTTP client for API calls
- **Room Database** - SQLite abstraction layer
- **Glide Compose** - Image loading and caching
- **YouTube Player** - Embedded video playback
- **Kotlin Coroutines** - Asynchronous programming

## Installation

### Option 1: Direct APK Download
1. Download the latest APK from apk folder
2. Install the downloaded APK file

## Architecture

```
📱 Presentation (UI)
   ├── Screens (Composables)
   ├── ViewModels
   └── Components
   
🔄 Domain (Business Logic)
   ├── Entities
   ├── Repository Interfaces
   └── Common Resources
   
💾 Data (External Sources)
   ├── Remote (API)
   ├── Local (Database)
   ├── Repository Implementation
   └── Mappers
```

## App Screens

### Anime List Screen
- Grid layout of anime cards with posters
- Search bar for finding specific anime
- Pull-to-refresh functionality
- Loading states and error handling

### Anime Detail Screen
- Hero image with poster/trailer preview
- Watch Trailer button (opens floating player)
- Comprehensive info: episodes, score, rank, type, status
- Genre tags and studio information
- Full synopsis

### Floating Video Player
- Draggable overlay that stays on top
- YouTube trailer playback
- Play/pause/close controls
- Maintains position when scrolling

## API

This app uses the [Jikan API](https://jikan.moe/) - a free MyAnimeList API that requires no authentication.

## Acknowledgments

- [Jikan API](https://jikan.moe/) - Free MyAnimeList API
- [Material Design](https://material.io/) - Design system
- [Jetpack Compose](https://developer.android.com/jetpack/compose) - UI toolkit

---