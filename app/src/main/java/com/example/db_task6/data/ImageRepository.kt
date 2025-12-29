package com.example.db_task6.data

import com.example.db_task6.data.db.ImageEntity
import com.example.db_task6.data.db.PAGE_SIZE
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ImageRepository(
    private val localDataSource: LocalDataSource = LocalDataSource(),
    private val remoteDataSource: RemoteDataSource = RemoteDataSource()
) {
    suspend fun getImages(
        theme: String,
        page: Int,
    ): List<ImageModel> {
        return withContext(Dispatchers.IO) {
            try {
                val remote = remoteDataSource.getImages(theme, page)

                val mappedImages = remote.photos?.photo?.map {
                    ImageEntity(
                        id = it.id.orEmpty(),
                        owner = it.owner,
                        secret = it.secret,
                        server = it.server,
                    )
                }.orEmpty().toTypedArray()

                localDataSource.insertImages(*mappedImages)

                remote.photos?.photo?.map { it.toModel() }.orEmpty()
            } catch (_: Exception) {
                val dbImages = localDataSource.getSomeImages(page * PAGE_SIZE)
                dbImages.map { it.toModel() }
            }
        }
    }
}
