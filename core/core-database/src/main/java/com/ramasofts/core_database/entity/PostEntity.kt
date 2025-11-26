package com.ramasofts.core_database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey val id: String,
    val username: String,
    val profileImage: String,
    val imageUrl: String,
    val caption: String
)