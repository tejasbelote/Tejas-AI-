package com.tejasai.app.data.remote

import android.graphics.Bitmap
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import com.tejasai.app.domain.model.Message
import com.tejasai.app.domain.model.MessageRole
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiService(private val apiKey: String) {
    private val generativeModel: GenerativeModel by lazy {
        GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = apiKey
        )
    }
    
    suspend fun sendMessage(
        userMessage: String,
        images: List<Bitmap>,
        chatHistory: List<Message>
    ): String = withContext(Dispatchers.IO) {
        try {
            // Build conversation history
            val conversationHistory = chatHistory.map { message ->
                when (message.role) {
                    MessageRole.USER -> content("user") { 
                        text(message.content)
                        // In a real app, we might want to reload images from paths here if we want full multi-turn image context,
                        // but for now let's stick to text history + current image for simplicity or just text history.
                        // Gemini Pro Vision (gemini-1.5-flash) supports multi-turn with images.
                        // If we had the bitmaps loaded, we would add them here.
                    }
                    MessageRole.ASSISTANT -> content("model") { text(message.content) }
                }
            }
            
            // Add the new user message with images
            val inputContent = content("user") {
                text(userMessage)
                images.forEach { image(it) }
            }
            
            val allMessages = conversationHistory + inputContent
            
            // Generate response
            val response = generativeModel.generateContent(*allMessages.toTypedArray())
            
            response.text ?: "Sorry, I couldn't generate a response."
        } catch (e: Exception) {
            e.printStackTrace()
            "Error: ${e.message ?: "Unknown error occurred."}"
        }
    }
}
