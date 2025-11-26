package com.ramasofts.core_database.mapper

import com.ramasofts.core_database.entity.PostEntity
import com.ramasofts.core_network.model.PostNetworkModel

fun PostNetworkModel.toEntity(): PostEntity {
    return PostEntity(
        id = id,
        username = username,
        profileImage = profileImage,
        imageUrl = postImage,
        caption = caption
    )
}