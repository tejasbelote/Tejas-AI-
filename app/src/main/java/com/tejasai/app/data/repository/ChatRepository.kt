package com.tejasai.app.data.repository

import android.graphics.Bitmap
import com.tejasai.app.data.local.TejasAIDatabase
import com.tejasai.app.data.local.dao.ChatDao
import com.tejasai.app.data.local.dao.MessageDao
import com.tejasai.app.data.mapper.toDomain
import com.tejasai.app.data.mapper.toEntity
import com.tejasai.app.data.remote.GeminiService
import com.tejasai.app.domain.model.Chat
import com.tejasai.app.domain.model.Message
import com.tejasai.app.domain.model.MessageRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class ChatRepository(
    private val database: TejasAIDatabase,
    private val geminiService: GeminiService
) {
    private val chatDao: ChatDao = database.chatDao()
    private val messageDao: MessageDao = database.messageDao()
    
    fun getAllChats(): Flow<List<Chat>> {
        return chatDao.getAllChats().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    fun getMessagesByChatId(chatId: Long): Flow<List<Message>> {
        return messageDao.getMessagesByChatId(chatId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    suspend fun createChat(title: String = "New Chat"): Long {
        val chat = Chat(title = title)
        return chatDao.insertChat(chat.toEntity())
    }
    
    suspend fun deleteChat(chatId: Long) {
        chatDao.deleteChat(chatId)
    }
    
    suspend fun updateChatTitle(chatId: Long, title: String) {
        val chat = chatDao.getChatById(chatId)?.toDomain()
        if (chat != null) {
            chatDao.updateChat(chat.copy(title = title, updatedAt = System.currentTimeMillis()).toEntity())
        }
    }
    
    suspend fun getMessagesList(chatId: Long): List<Message> {
        return messageDao.getMessagesByChatId(chatId)
            .map { entities -> entities.map { it.toDomain() } }
            .first()
    }
    
    suspend fun sendMessage(
        chatId: Long, 
        userMessage: String, 
        images: List<Bitmap> = emptyList(),
        imagePaths: List<String> = emptyList()
    ): Message {
        // Save user message
        val userMessageEntity = Message(
            chatId = chatId,
            content = userMessage,
            role = MessageRole.USER,
            images = images, // Not saved to DB in this simple entity, but used for UI temporarily if needed or we rely on paths
            imagePaths = imagePaths
        )
        messageDao.insertMessage(userMessageEntity.toEntity())
        
        // Update chat timestamp and title
        val chat = chatDao.getChatById(chatId)?.toDomain()
        if (chat != null) {
            chatDao.updateChat(chat.copy(updatedAt = System.currentTimeMillis()).toEntity())
            if (chat.title == "New Chat") {
                 val newTitle = if (userMessage.length > 30) userMessage.take(30) + "..." else userMessage
                 chatDao.updateChat(chat.copy(title = newTitle, updatedAt = System.currentTimeMillis()).toEntity())
            }
        }
        
        // Get current messages for context
        val currentMessages = getMessagesList(chatId)
        
        // Get AI response with images
        val aiResponse = geminiService.sendMessage(userMessage, images, currentMessages)
        
        // Save AI response
        val assistantMessage = Message(
            chatId = chatId,
            content = aiResponse,
            role = MessageRole.ASSISTANT
        )
        messageDao.insertMessage(assistantMessage.toEntity())
        
        return assistantMessage
    }
}
