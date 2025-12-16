# Tejas AI - Setup Guide

## Quick Start

### 1. Get Your Gemini API Key
1. Visit https://makersuite.google.com/app/apikey
2. Sign in and create an API key
3. Copy your API key

### 2. Add API Key to App
Open `app/src/main/java/com/tejasai/app/util/Config.kt` and replace:
```kotlin
const val GEMINI_API_KEY = "YOUR_GEMINI_API_KEY_HERE"
```
with your actual API key.

### 3. Build and Run
- Open in Android Studio
- Sync Gradle
- Run on device/emulator

## Features
✅ ChatGPT-like interface
✅ Google Gemini AI integration
✅ Local Room database storage
✅ MVVM architecture
✅ Material Design 3 UI

## Architecture
- **MVVM Pattern**: ViewModel manages UI state
- **Repository Pattern**: Single source of truth
- **Room Database**: Local storage on device
- **StateFlow**: Reactive state management
- **Jetpack Compose**: Modern declarative UI

## Important Notes
- All chats are stored locally on your device
- Internet connection required for AI responses
- Keep your API key secure!

