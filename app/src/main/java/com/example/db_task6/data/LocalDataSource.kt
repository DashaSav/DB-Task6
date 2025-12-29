package com.example.db_task6.data

import com.example.db_task6.ImageApp
import com.example.db_task6.data.db.AppDatabase
import com.example.db_task6.data.db.ImageEntity
import com.example.db_task6.data.db.PAGE_SIZE

class LocalDataSource {
    private val dao = AppDatabase.getDatabase(ImageApp.appContext).imageDao()

    suspend fun getImages() =
        dao.getAllImages()

    suspend fun insertImages(vararg images: ImageEntity) =
        dao.insertImages(*images)

    suspend fun getSomeImages(skip: Int, limit: Int = PAGE_SIZE) =
        dao.getSomeImages(skip, limit)
}
