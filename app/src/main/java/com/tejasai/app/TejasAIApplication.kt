package com.tejasai.app

import android.app.Application
import androidx.room.Room
import com.tejasai.app.data.local.TejasAIDatabase
import com.tejasai.app.data.remote.GeminiService
import com.tejasai.app.data.repository.ChatRepository
import com.tejasai.app.data.repository.SettingsRepository

class TejasAIApplication : Application() {
    val database: TejasAIDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            TejasAIDatabase::class.java,
            "tejas_ai_database"
        ).build()
    }
    
    val geminiService: GeminiService by lazy {
        GeminiService(com.tejasai.app.util.Config.GEMINI_API_KEY)
    }
    
    val repository: ChatRepository by lazy {
        ChatRepository(database, geminiService)
    }

    val settingsRepository: SettingsRepository by lazy {
        SettingsRepository(applicationContext)
    }
    
    companion object {
        lateinit var instance: TejasAIApplication
            private set
    }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
