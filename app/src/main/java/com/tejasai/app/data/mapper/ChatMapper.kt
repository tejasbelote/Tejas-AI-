package com.tejasai.app.data.mapper

import com.tejasai.app.data.local.entity.ChatEntity
import com.tejasai.app.domain.model.Chat

fun ChatEntity.toDomain(): Chat {
    return Chat(
        id = id,
        title = title,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Chat.toEntity(): ChatEntity {
    return ChatEntity(
        id = id,
        title = title,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

