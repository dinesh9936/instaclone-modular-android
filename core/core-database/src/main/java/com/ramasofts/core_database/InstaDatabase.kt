package com.ramasofts.core_database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ramasofts.core_database.dao.PostDao
import com.ramasofts.core_database.entity.PostEntity

@Database(
    entities = [PostEntity::class],
    version = 2,
    exportSchema = false
)
abstract class InstaDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao
}