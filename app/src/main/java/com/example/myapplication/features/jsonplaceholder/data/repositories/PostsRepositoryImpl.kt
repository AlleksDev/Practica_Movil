package com.example.myapplication.features.jsonplaceholder.data.repositories

import com.example.myapplication.core.network.JsonPlaceholderApi
import com.example.myapplication.features.jsonplaceholder.data.datasources.remote.mapper.toDomain
import com.example.myapplication.features.jsonplaceholder.domain.entities.Post
import com.example.myapplication.features.jsonplaceholder.domain.repositories.PostsRepository

class PostsRepositoryImpl(
    private val api: JsonPlaceholderApi
): PostsRepository {
    override suspend fun getPosts(): List<Post> {
        val response = api.getPosts()
        return response.map {it.toDomain()}
    }
}