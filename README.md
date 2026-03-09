# Callendar Android

A calendar application for tracking earnings calls, converted from iOS to Android.

## Features

- 📅 Track earnings calls by sector (Digital, Social, Ads, Game, Fintech)
- 🌍 Multi-timezone support (EST, PST, CET, CST, CHN, JST, HKT, etc.)
- 👥 Admin and Viewer modes
- 🔗 WebView integration for meeting links
- 💾 Local caching with Room database
- ☁️ Cloud sync with Supabase
- ✨ Material Design 3 UI

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Repository pattern
- **Dependency Injection**: Hilt
- **Local Database**: Room
- **Backend**: Supabase
- **Async**: Kotlin Coroutines + Flow

## Project Structure

```
app/src/main/java/com/example/callendar/
├── data/           # Data layer (Models, DAO, Database, Repository)
├── di/             # Dependency injection modules
├── ui/             # UI layer (Screens, Components, Navigation)
├── utils/          # Utility classes
├── viewmodel/      # ViewModels
└── CallendarApplication.kt
```

## Setup

1. Clone the repository
2. Open in Android Studio
3. Configure Supabase in `data/SupabaseClient.kt`:
   ```kotlin
   private const val SUPABASE_URL = "https://your-project.supabase.co"
   private const val SUPABASE_KEY = "your-anon-key"
   ```
4. Sync Gradle and run

## Database Schema

### earning_calls
- id: Int (Primary Key)
- season: String
- stockSymbol: String
- time: Long (timestamp)
- link: String
- createdAt: Long
- updatedAt: Long

### companies
- symbol: String (Primary Key)
- name: String
- sectorId: Int
- tier: Int

### sectors
- id: Int (Primary Key)
- name: String
- colorHex: String
- imageString: String

## Building

```bash
./gradlew assembleDebug
```

## Testing

```bash
./gradlew test
./gradlew connectedAndroidTest
```

## License

MIT