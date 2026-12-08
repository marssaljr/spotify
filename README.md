# Spotify Home Clone 🎵

A pixel-perfect clone of the Spotify home screen built with **Kotlin** and **Jetpack Compose**. This project was created purely for educational purposes to learn modern Android development.

---

## 📱 Preview

<table>
  <tr>
    <td><strong>Home Screen</strong></td>
  </tr>
  <tr>
    <td><img src="screenshots/img.png" alt="Home Screen" width="258"/></td>
    <td><img src="screenshots/installed.jpeg" alt="Home Screen" width="608"/></td>
  </tr>
</table>

---

## 🎬 Development Video

[![Watch the development process](screenshots/img_1.png)](https://onedrive.live.com/?photosData=%2Fshare%2F56F51BF5E5849404%21sdd299af048ae4c81896c2f53add52f6e%3Fithint%3Dvideo%26e%3D8BJkeR%26migratedtospo%3Dtrue&cid=56F51BF5E5849404&redeem=aHR0cHM6Ly8xZHJ2Lm1zL3YvYy81NmY1MWJmNWU1ODQ5NDA0L0lRRHdtaW5kcmtpQlRJbHNMMU90MVM5dUFhOEdOVW55U1ZtVERWazhOM1k0UWxVP2U9OEJKa2VS&view=8)

---

## 📥 Download APK

| Version            | Download                                                     | Size    | Min SDK                 |
|--------------------|--------------------------------------------------------------|---------|-------------------------|
| **v1.0.0 (Debug)** | [📱 Download APK](https://github.com/marssaljr/spotify/releases/download/v1.0.0/app-release.apk) | ~8.29 MB | Android 17.0 (API 37.0) |

> **Note:** The debug APK is available in the repository. For a release build, run `./gradlew assembleRelease`.

---

## ✨ Features Implemented

- 🏠 **Home Screen** — Recreates Spotify's main feed layout
- 🎨 **Material 3 Design** — Modern Material You're theming with dynamic colors
- 🔄 **Horizontal Carousels** — Scrollable sections ("Get Started", "Your Shows", "Made for You")
- 🖼️ **Image Loading** — Coil 3 for efficient network image loading
- 🎵 **Custom Cards** — Mix cards, podcast/show cards with gradient backgrounds
- 🧭 **Bottom Navigation** — 4-tab navigation (Home, Search, Your Library, Premium)
- 📱 **Edge-to-Edge** — Modern window insets handling
- 🌙 **Dark Theme** — Spotify-inspired dark color scheme

---

## 🛠 Tech Stack

| Category          | Technology                   |
|-------------------|------------------------------|
| **Language**      | Kotlin                       |
| **UI Framework**  | Jetpack Compose (Material 3) |
| **Architecture**  | Single Activity + Compose    |
| **Image Loading** | Coil 3                       |
| **Build System**  | Gradle (KTS)                 |
| **Min SDK**       | 24 (Android 17.0)            |
| **Target SDK**    | 37                           |
| **Compile SDK**   | 37                           |
| **Java Version**  | 11                           |

---

## 🏗 Project Structure

```
app/src/main/java/com/marssaljr/lifeos/
├── MainActivity.kt          # Entry point, sets up theme & scaffold
├── Scaffolded.kt            # Main scaffold with bottom nav & lazy column
├── TopBarNavigation.kt      # Top app bar with profile, notifications, settings
├── CarouselSection.kt       # Reusable horizontal carousel component
├── MixCard.kt               # Music mix card with gradient background
├── YourshowsCard.kt         # Podcast/show card component
└── ui/theme/
    ├── Theme.kt             # Material 3 theme setup
    ├── Color.kt             # Color palette (Spotify-inspired)
    └── Type.kt              # Typography scale
```

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** Koala (2024.1.2) or newer
- **JDK 11** or higher
- **Android SDK** with API 37

### Installation

```bash
# Clone the repository
git clone https://github.com/marssaljr/spotify.git
cd spotify

# Open in Android Studio
# File → Open → Select the project folder

# Build and run
# Click ▶️ Run or use ./gradlew installDebug
```

### Build Commands

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Generate APK location
# Debug: app/build/outputs/apk/debug/app-debug.apk
# Release: app/build/outputs/apk/release/app-release.apk
```

---

## 📚 What I Learned

This project was built as a learning exercise covering:

- ✅ **Jetpack Compose fundamentals** — Composables, state, recomposition
- ✅ **Material 3 theming** — Colors, typography, shapes, dark mode
- ✅ **Lazy layouts** — `LazyColumn`, `LazyRow` for performant lists
- ✅ **State management** — `remember`, `mutableStateOf`, `derivedStateOf`
- ✅ **Coil image loading** — Async images with placeholders, crossfade
- ✅ **Navigation patterns** — Bottom navigation with tab state
- ✅ **Custom layouts** — Gradient cards, overlapping elements
- ✅ **Edge-to-edge UI** — Window insets, system bars handling

---

## 🔮 Future Improvements

- [ ] Add Search screen implementation
- [ ] Add Your Library screen
- [ ] Implement actual music playback (ExoPlayer)
- [ ] Add animations & transitions (Shared element transitions)
- [ ] Connect to Spotify Web API for real data
- [ ] Add unit & UI tests
- [ ] Implement offline caching
- [ ] Add settings/preferences screen

---

## 📄 License

This project is for **educational purposes only**. It is not affiliated with, endorsed by, or connected to Spotify AB. All Spotify trademarks, logos, and content belong to their respective owners.

---

## 👨‍💻 Author

**Marcos Sal Jr.**
- GitHub: [@marssaljr](https://github.com/marssaljr)
- LinkedIn: [marssaljr](https://linkedin.com/in/marssaljr)

---

## ⭐ Show Your Support

If this project helped you learn, please consider giving it a ⭐ on GitHub!

---

*Built with ❤️ and Kotlin for learning purposes*