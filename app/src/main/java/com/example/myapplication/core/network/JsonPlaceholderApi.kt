package com.example.myapplication.core.network

import com.example.myapplication.features.jsonplaceholder.data.datasources.remote.model.PostsDto
import retrofit2.http.GET

interface JsonPlaceholderApi {
    @GET("posts")
    suspend fun getPosts(): List<PostsDto>
}