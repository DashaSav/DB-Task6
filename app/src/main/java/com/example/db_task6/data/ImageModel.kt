package com.example.db_task6.data

import com.example.db_task6.data.db.ImageEntity

data class ImageModel(
    val id: String,
    val owner: String,
    val secret: String,
    val server: String
)

fun ImageEntity.toModel() = ImageModel(
    id = id,
    owner = owner.orEmpty(),
    secret = secret.orEmpty(),
    server = server.orEmpty()
)

fun Photo.toModel() = ImageModel(
    id = id.orEmpty(),
    owner = owner.orEmpty(),
    secret = secret.orEmpty(),
    server = server.orEmpty()
)
