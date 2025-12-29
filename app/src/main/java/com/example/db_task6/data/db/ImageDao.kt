package com.example.db_task6.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

const val PAGE_SIZE = 20

@Dao
interface ImageDao {
    @Insert
    suspend fun insertImages(vararg images: ImageEntity)

    @Query("SELECT * FROM images")
    suspend fun getAllImages(): List<ImageEntity>

    @Query("SELECT * FROM images WHERE id = :id" )
    suspend fun getImage(id: String): ImageEntity?

    @Query("SELECT * FROM images LIMIT :limit OFFSET :skip")
    suspend fun getSomeImages(skip: Int, limit: Int = PAGE_SIZE): List<ImageEntity>
}
