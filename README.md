# YouTube Music Clone (Android)

A modern, native Android music application built with **Kotlin** and **Jetpack Compose**. This app serves as a functional clone of YouTube Music, allowing users to search for tracks, stream full audio in the background, and manage a local library of liked songs.

## 🚀 Features

*   **🔍 Search:** Real-time search for songs and artists using the YouTube Music InnerTube API.
*   **🎵 Audio Streaming:** Full audio playback extracted directly from YouTube (no 30-second limits).
*   **🎧 Background Playback:** Utilizes **AndroidX Media3 (ExoPlayer)** for seamless background streaming and system media control integration.
*   **❤️ Local Library:** Save your favorite tracks to a local "Liked Songs" collection using **Room Database**.
*   **📱 Modern UI:** Clean, responsive interface built entirely with **Jetpack Compose** and **Material 3**.
*   **🧭 Navigation:** Intuitive bottom navigation to switch between Search and Library views.
*   **⏯️ Persistent Player:** A persistent "Now Playing" bar that stays visible while you browse.

## 🛠️ Tech Stack

*   **UI Framework:** Jetpack Compose (Material 3)
*   **Architecture:** MVVM + Clean Architecture
*   **Dependency Injection:** Hilt
*   **Media Playback:** AndroidX Media3 (ExoPlayer, MediaSession)
*   **Networking:** Ktor (Client-side requests to InnerTube API)
*   **Local Storage:** Room Persistence Library
*   **Concurrency:** Kotlin Coroutines & Flow
*   **Image Loading:** Coil

## 📂 Project Structure

*   `data/`: Contains API wrappers (InnerTube), DTOs, Room entities, and repository implementations.
*   `domain/`: Contains core business logic, domain models, and repository interfaces.
*   `media/`: Handles the `MediaLibraryService` and `MusicController` for ExoPlayer integration.
*   `ui/`: Contains all Compose screens, ViewModels, and theme configurations.

## 🛠️ Getting Started

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/cosmos-pi/music-app.git
    ```
2.  **Open in Android Studio:** Open the project folder in Android Studio (Iguana or newer recommended).
3.  **Build & Run:** Sync Gradle and run the app on an emulator or physical device (Android 8.0+).

## ⚠️ Disclaimer

This project is for educational purposes only. It uses the undocumented YouTube Music InnerTube API. Use at your own risk. This app is not affiliated with or endorsed by Google or YouTube.

---
Built with ❤️ by Gemini CLI
