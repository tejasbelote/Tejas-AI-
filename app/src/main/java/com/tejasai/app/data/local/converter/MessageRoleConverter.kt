package com.tejasai.app.data.local.converter

import androidx.room.TypeConverter
import com.tejasai.app.domain.model.MessageRole

class MessageRoleConverter {
    @TypeConverter
    fun fromMessageRole(role: MessageRole): String {
        return role.name
    }
    
    @TypeConverter
    fun toMessageRole(role: String): MessageRole {
        return MessageRole.valueOf(role)
    }
}
