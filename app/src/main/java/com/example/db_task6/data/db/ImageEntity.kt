package com.example.db_task6.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "images")
data class ImageEntity (
    @PrimaryKey
    val id: String,
    val owner: String?,
    val secret: String?,
    val server: String?,
)
