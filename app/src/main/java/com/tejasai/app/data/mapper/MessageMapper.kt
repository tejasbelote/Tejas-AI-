package com.tejasai.app.data.mapper

import com.tejasai.app.data.local.entity.MessageEntity
import com.tejasai.app.domain.model.Message

fun MessageEntity.toDomain(): Message {
    return Message(
        id = id,
        chatId = chatId,
        content = content,
        role = role,
        timestamp = timestamp,
        imagePaths = if (imagePaths.isBlank()) emptyList() else imagePaths.split(",")
    )
}

fun Message.toEntity(): MessageEntity {
    return MessageEntity(
        id = id,
        chatId = chatId,
        content = content,
        role = role,
        timestamp = timestamp,
        imagePaths = imagePaths.joinToString(",")
    )
}
