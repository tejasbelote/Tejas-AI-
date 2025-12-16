package com.tejasai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tejasai.app.ui.screen.ChatListScreen
import com.tejasai.app.ui.screen.ChatScreen
import com.tejasai.app.ui.theme.TejasAITheme
import com.tejasai.app.ui.viewmodel.ChatViewModel
import com.tejasai.app.ui.viewmodel.ChatViewModelFactory
import com.tejasai.app.ui.viewmodel.SettingsViewModel
import com.tejasai.app.ui.viewmodel.SettingsViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsViewModel: SettingsViewModel = viewModel(
                factory = SettingsViewModelFactory(TejasAIApplication.instance.settingsRepository)
            )
            val isDarkTheme by settingsViewModel.isDarkTheme.collectAsStateWithLifecycle()
            val systemDarkTheme = isSystemInDarkTheme()
            
            TejasAITheme(
                darkTheme = isDarkTheme ?: systemDarkTheme
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TejasAIApp(settingsViewModel = settingsViewModel, isDarkTheme = isDarkTheme ?: systemDarkTheme)
                }
            }
        }
    }
}

@Composable
fun TejasAIApp(
    settingsViewModel: SettingsViewModel,
    isDarkTheme: Boolean
) {
    var selectedChatId by remember { mutableStateOf<Long?>(null) }
    val viewModel: ChatViewModel = viewModel(
        factory = ChatViewModelFactory(TejasAIApplication.instance.repository)
    )
    
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    
    // Auto-select chat when it's created and set as current
    LaunchedEffect(uiState.currentChatId) {
        if (uiState.currentChatId != null && selectedChatId != uiState.currentChatId) {
            selectedChatId = uiState.currentChatId
        }
    }
    
    if (selectedChatId != null) {
        BackHandler {
            selectedChatId = null
            viewModel.selectChat(null) // Clear viewmodel state to prevent sticking
        }
        ChatScreen(
            onBackClick = {
                selectedChatId = null
                viewModel.selectChat(null) // Clear viewmodel state to prevent sticking
            },
            viewModel = viewModel
        )
    } else {
        ChatListScreen(
            onChatSelected = { chatId ->
                selectedChatId = chatId
                viewModel.selectChat(chatId)
            },
            viewModel = viewModel, // IMPORTANT: Pass the same viewModel instance
            isDarkTheme = isDarkTheme,
            onThemeToggle = { settingsViewModel.setDarkTheme(!isDarkTheme) }
        )
    }
}
