package com.example.myapplication.features.jsonplaceholder.data.datasources.remote.mapper

import com.example.myapplication.features.jsonplaceholder.data.datasources.remote.model.PostsDto
import com.example.myapplication.features.jsonplaceholder.domain.entities.Post

fun PostsDto.toDomain(): Post {
    return Post(
        id = this.id,
        body = this.body,
        title = this.title,
        userId = this.userId,
    )
}