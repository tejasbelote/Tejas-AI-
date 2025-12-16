package com.tejasai.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.tejasai.app.data.local.dao.ChatDao
import com.tejasai.app.data.local.dao.MessageDao
import com.tejasai.app.data.local.entity.ChatEntity
import com.tejasai.app.data.local.entity.MessageEntity

@Database(
    entities = [ChatEntity::class, MessageEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TejasAIDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
    abstract fun messageDao(): MessageDao
}
