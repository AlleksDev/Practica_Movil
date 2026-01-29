package com.example.myapplication.features.jsonplaceholder.di

import com.example.myapplication.core.di.AppContainer
import com.example.myapplication.features.jsonplaceholder.domain.usecases.GetPostsUseCase
import com.example.myapplication.features.jsonplaceholder.presentation.viewmodels.PostsViewModelFactory

class PostsModule(
    private val appContainer: AppContainer
) {
    private fun provideGetPostsUseCase(): GetPostsUseCase {
        return GetPostsUseCase(appContainer.postsRepository)
    }

    fun providePostsViewModelFactory(): PostsViewModelFactory {
        return PostsViewModelFactory(
            getPostsUseCase = provideGetPostsUseCase()
        )
    }
}