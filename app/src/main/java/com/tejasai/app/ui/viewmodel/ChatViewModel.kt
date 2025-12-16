package com.tejasai.app.ui.viewmodel

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.tejasai.app.data.repository.ChatRepository
import com.tejasai.app.domain.model.Chat
import com.tejasai.app.domain.model.Message
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ChatUiState(
    val chats: List<Chat> = emptyList(),
    val currentChatId: Long? = null,
    val messages: List<Message> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSendingMessage: Boolean = false
)

class ChatViewModel(private val repository: ChatRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()
    
    private var messageCollectionJob: Job? = null
    
    init {
        loadChats()
    }
    
    private fun loadChats() {
        viewModelScope.launch {
            repository.getAllChats().collect { chats ->
                _uiState.value = _uiState.value.copy(chats = chats)
            }
        }
    }
    
    fun createNewChat() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                val chatId = repository.createChat()
                _uiState.value = _uiState.value.copy(
                    currentChatId = chatId,
                    messages = emptyList(),
                    isLoading = false
                )
                loadMessages(chatId)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to create chat"
                )
            }
        }
    }
    
    fun selectChat(chatId: Long?) {
        _uiState.value = _uiState.value.copy(currentChatId = chatId)
        if (chatId != null) {
            loadMessages(chatId)
        } else {
            messageCollectionJob?.cancel()
            _uiState.value = _uiState.value.copy(messages = emptyList())
        }
    }
    
    private fun loadMessages(chatId: Long) {
        messageCollectionJob?.cancel()
        messageCollectionJob = viewModelScope.launch {
            repository.getMessagesByChatId(chatId).collect { messages ->
                _uiState.value = _uiState.value.copy(messages = messages)
            }
        }
    }
    
    fun sendMessage(message: String, images: List<Bitmap> = emptyList(), imagePaths: List<String> = emptyList()) {
        val currentChatId = _uiState.value.currentChatId
        if (currentChatId == null || (message.isBlank() && images.isEmpty())) return
        
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isSendingMessage = true, error = null)
                repository.sendMessage(currentChatId, message, images, imagePaths)
                _uiState.value = _uiState.value.copy(isSendingMessage = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSendingMessage = false,
                    error = e.message ?: "Failed to send message"
                )
            }
        }
    }
    
    fun deleteChat(chatId: Long) {
        viewModelScope.launch {
            try {
                repository.deleteChat(chatId)
                if (_uiState.value.currentChatId == chatId) {
                    messageCollectionJob?.cancel()
                    _uiState.value = _uiState.value.copy(
                        currentChatId = null,
                        messages = emptyList()
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to delete chat"
                )
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

class ChatViewModelFactory(private val repository: ChatRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ChatViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ChatViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
