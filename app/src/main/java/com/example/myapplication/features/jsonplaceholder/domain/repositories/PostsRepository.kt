package com.example.myapplication.features.jsonplaceholder.domain.repositories

import com.example.myapplication.features.jsonplaceholder.domain.entities.Post

interface PostsRepository {
    suspend fun getPosts(): List<Post>
}