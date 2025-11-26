package com.ramasofts.core_database.model

import com.ramasofts.core_database.entity.PostEntity
import com.ramasofts.core_network.model.PostNetworkModel

fun PostNetworkModel.toEntity(): PostEntity {
    return PostEntity(
        id = id,
        title = title,
        url = url,
        thumbnailUrl = thumbnailUrl,
        albumId = albumId
    )
}