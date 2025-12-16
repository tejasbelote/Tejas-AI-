package com.tejasai.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.tejasai.app.domain.model.MessageRole

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val chatId: Long,
    val content: String,
    val role: MessageRole,
    val timestamp: Long,
    val imagePaths: String = "" // Comma separated paths for simplicity in this MVP
)
