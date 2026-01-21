# Snake Game for Android

A modern Snake game built with Kotlin following Android best practices and MVVM architecture.

## Features

### Core Gameplay
- Classic Snake mechanics: move, eat food, grow, avoid collisions
- Grid-based movement and rendering
- Smooth swipe controls and on-screen directional buttons
- Pause/Resume functionality

### Difficulty Levels
- **Easy**: Slower speed, 15x15 grid
- **Medium**: Moderate speed, 20x20 grid  
- **Hard**: Fast speed, 25x25 grid

### Score System
- Real-time score display during gameplay
- High score persistence per difficulty level
- High score celebration on new records

### Sound & Music
- Background music during gameplay
- Sound effects for eating food, game over, and menu interactions
- Settings to toggle sound effects and music independently

### UI Screens
- **Main Menu**: Play, High Scores, Settings
- **Difficulty Selection**: Choose your challenge level
- **Game Screen**: Live gameplay with controls
- **Game Over Screen**: Show score and replay options
- **High Scores**: View best scores for each difficulty
- **Settings**: Control audio and other preferences

## Tech Stack

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI**: XML layouts with ViewBinding
- **Navigation**: Android Navigation Component
- **Persistence**: SharedPreferences
- **Concurrency**: Kotlin Coroutines
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## Architecture Overview

### Package Structure
```
com.lilsmirk.snake/
├── ui/
│   ├── MainActivity.kt
│   ├── fragments/
│   │   ├── MenuFragment.kt
│   │   ├── DifficultyFragment.kt
│   │   ├── GameFragment.kt
│   │   ├── GameOverFragment.kt
│   │   ├── SettingsFragment.kt
│   │   └── HighScoresFragment.kt
│   └── views/
│       └── GameView.kt (Custom View for game rendering)
├── viewmodel/
│   ├── GameViewModel.kt
│   └── SettingsViewModel.kt
├── model/
│   ├── Position.kt
│   ├── Direction.kt
│   ├── Difficulty.kt
│   ├── Snake.kt
│   ├── Food.kt
│   └── GameState.kt
├── data/
│   └── PreferencesManager.kt
└── utils/
    └── SoundManager.kt
```

### MVVM Pattern
- **Model**: Game logic (Snake, Food, Position, Direction)
- **View**: Fragments and Custom Views
- **ViewModel**: Game state management and business logic

### Key Components

#### GameViewModel
- Manages game state and lifecycle
- Handles snake movement through coroutines
- Tracks score and collision detection
- Exposes LiveData for UI observation

#### GameView
- Custom View for rendering the game board
- Handles swipe gestures for direction control
- Draws snake, food, and grid

#### PreferencesManager
- Persists high scores per difficulty
- Saves user settings (sound, music, vibration)

#### SoundManager
- Manages sound effects and background music
- Integrates with user preferences

## Building and Running

### Prerequisites
- Android Studio (Arctic Fox or later)
- JDK 17
- Android SDK 34

### Build Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd snake-android
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory
   - Wait for Gradle sync to complete

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run on emulator or device**
   - Connect an Android device via USB (with USB debugging enabled)
   - OR start an Android Virtual Device (AVD) from Android Studio
   - Click the "Run" button (green play icon) in Android Studio
   - OR use the command line:
   ```bash
   ./gradlew installDebug
   ```

### Generate APK

```bash
# Debug APK
./gradlew assembleDebug

# Release APK (requires signing configuration)
./gradlew assembleRelease
```

The APK will be generated in `app/build/outputs/apk/`

## How to Play

1. **Launch the app** and tap "Play" from the main menu
2. **Select difficulty**: Easy, Medium, or Hard
3. **Control the snake**:
   - Swipe up/down/left/right on the game board
   - OR use the directional buttons at the bottom
4. **Objective**: Eat the red food to grow and increase your score
5. **Avoid**: 
   - Hitting the walls
   - Running into your own body
6. **Pause**: Tap the pause button to pause/resume
7. **Game Over**: When you collide, view your score and optionally replay

## Settings

- **Sound Effects**: Toggle game sound effects (eating, game over, clicks)
- **Background Music**: Toggle music during gameplay
- **Vibration**: Toggle haptic feedback (for future implementation)

## High Scores

- High scores are saved separately for each difficulty level
- Scores persist across app sessions
- Reset all scores from the High Scores screen

## Future Enhancements

Potential features for future versions:
- Power-ups (speed boost, invincibility, score multiplier)
- Different game modes (time attack, endless, obstacles)
- Online leaderboards
- Customizable themes and snake skins
- Multiplayer support
- Achievements and rewards
- Actual sound files (currently using tone generator)

## Testing

The app has been structured to support testing:
- Unit tests for ViewModels and business logic
- UI tests for Fragment navigation and interactions

Run tests:
```bash
./gradlew test           # Unit tests
./gradlew connectedAndroidTest  # Instrumentation tests
```

## License

This project is part of the Lilsmirk repository.

## Contributing

Contributions are welcome! Please follow these guidelines:
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Write or update tests as needed
5. Submit a pull request

## Troubleshooting

### Build Issues
- Ensure you have JDK 17 installed
- Update Android Studio to the latest version
- Sync Gradle files (File → Sync Project with Gradle Files)
- Clear Gradle cache: `./gradlew clean`

### Runtime Issues
- Check minimum SDK version (API 24+)
- Verify device/emulator has sufficient resources
- Check logcat for error messages

## Credits

Developed with modern Android development practices:
- Kotlin for concise, safe code
- AndroidX libraries for compatibility
- Material Design components for UI
- Navigation Component for app navigation
- Coroutines for asynchronous programming
