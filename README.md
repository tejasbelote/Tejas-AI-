# Tejas AI - ChatGPT-like Android Application

A modern Android chat application built with Jetpack Compose, powered by Google's Gemini AI API, with local database storage using Room.

## Features

- 🤖 **AI-Powered Conversations**: Uses Google Gemini API for intelligent responses
- 💬 **ChatGPT-like Interface**: Beautiful, modern UI with Material Design 3
- 💾 **Local Storage**: All chats and messages stored locally using Room Database
- 📱 **Modern Architecture**: Built with MVVM pattern, Repository pattern, and Clean Architecture principles
- 🎨 **Material Design 3**: Beautiful UI with dynamic theming support
- 🔄 **Real-time Updates**: Live chat updates using StateFlow and Compose

## Architecture

The app follows industry-standard patterns:

- **MVVM (Model-View-ViewModel)**: Separation of concerns
- **Repository Pattern**: Single source of truth for data
- **Clean Architecture**: Domain, Data, and UI layers
- **Room Database**: Local persistence layer
- **StateFlow**: Reactive state management
- **Jetpack Compose**: Modern declarative UI

## Project Structure

```
app/src/main/java/com/tejasai/app/
├── data/
│   ├── local/          # Room database entities, DAOs, and database
│   ├── remote/         # Gemini API service
│   ├── repository/     # Repository implementation
│   └── mapper/         # Data mappers
├── domain/
│   └── model/          # Domain models
├── ui/
│   ├── screen/         # Compose screens
│   ├── theme/          # Material Design theme
│   └── viewmodel/      # ViewModels
└── util/               # Utilities and configuration
```

## Setup Instructions

### 1. Get Your Gemini API Key

1. Visit [Google AI Studio](https://makersuite.google.com/app/apikey)
2. Sign in with your Google account
3. Click "Create API Key"
4. Copy your API key

### 2. Configure API Key

Open `app/src/main/java/com/tejasai/app/util/Config.kt` and replace `YOUR_GEMINI_API_KEY_HERE` with your actual API key:

```kotlin
const val GEMINI_API_KEY = "your-actual-api-key-here"
```

**Important**: For production apps, consider:
- Storing the key in `local.properties` (not tracked by git)
- Using BuildConfig
- Using Android Keystore for secure storage

### 3. Build and Run

1. Open the project in Android Studio
2. Sync Gradle files
3. Build and run on an emulator or physical device

## Dependencies

- **Jetpack Compose**: Modern UI toolkit
- **Room**: Local database
- **ViewModel & LiveData**: Architecture components
- **Coroutines**: Asynchronous programming
- **Google Generative AI SDK**: Gemini API integration
- **Material Design 3**: UI components

## Usage

1. **Create a New Chat**: Tap the "+" button in the chat list
2. **Send Messages**: Type your message and tap the send button
3. **View Chat History**: All conversations are saved locally
4. **Delete Chats**: Long press or use the delete button on a chat

## Database

The app uses Room Database to store:
- **Chats**: Chat sessions with title and timestamps
- **Messages**: Individual messages with role (user/assistant) and content

All data is stored locally on the device.

## API Model

The app uses `gemini-pro` model by default. You can change this in `GeminiService.kt`:

```kotlin
GenerativeModel(
    modelName = "gemini-pro",  // Change to gemini-pro-vision, etc.
    apiKey = apiKey
)
```

## Error Handling

The app includes comprehensive error handling:
- Network errors
- API key validation
- Database errors
- User-friendly error messages

## Future Enhancements

Potential improvements:
- [ ] Chat title auto-generation from first message
- [ ] Message search functionality
- [ ] Export chats
- [ ] Dark/Light theme toggle
- [ ] Voice input
- [ ] Image support with gemini-pro-vision
- [ ] Markdown rendering in messages

## License

This project is created for educational purposes.

## Support

For issues or questions, please check:
- [Google Gemini API Documentation](https://ai.google.dev/docs)
- [Android Developer Documentation](https://developer.android.com)

---

**Note**: Make sure to keep your API key secure and never commit it to version control!

# Tejas-AI-
