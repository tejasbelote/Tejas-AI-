package com.tejasai.app.domain.model

import android.graphics.Bitmap

data class Message(
    val id: Long = 0,
    val chatId: Long,
    val content: String,
    val role: MessageRole,
    val timestamp: Long = System.currentTimeMillis(),
    val images: List<Bitmap> = emptyList(), // For in-memory display before sending/during session
    val imagePaths: List<String> = emptyList() // For persistence
)
