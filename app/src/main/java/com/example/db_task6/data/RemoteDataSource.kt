package com.example.db_task6.data

class RemoteDataSource {
    private val api = ImageApi.create()

    suspend fun getImages(text: String, page: Int): FlickrResponse {
        val response = api.searchPhotos(text = text, page = page)

        return response
    }
}
