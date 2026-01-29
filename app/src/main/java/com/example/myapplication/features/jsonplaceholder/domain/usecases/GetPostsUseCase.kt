package com.example.myapplication.features.jsonplaceholder.domain.usecases

import com.example.myapplication.features.jsonplaceholder.domain.entities.Post
import com.example.myapplication.features.jsonplaceholder.domain.repositories.PostsRepository

class GetPostsUseCase(
    private val repository: PostsRepository
) {
    suspend operator fun invoke(): Result<List<Post>> {
        return try {
            val posts = repository.getPosts()
            if (posts.isEmpty()) {
                Result.failure(Exception("No se encontraron posts"))
            } else {
                Result.success(posts)
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}