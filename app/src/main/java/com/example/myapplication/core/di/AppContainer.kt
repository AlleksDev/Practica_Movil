package com.example.myapplication.core.di

import android.content.Context
import com.example.myapplication.core.network.JsonPlaceholderApi
import com.example.myapplication.features.jsonplaceholder.data.repositories.PostsRepositoryImpl
import com.example.myapplication.features.jsonplaceholder.domain.repositories.PostsRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class AppContainer(context: Context) {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val jsonPlaceholderApi: JsonPlaceholderApi by lazy {
        retrofit.create(JsonPlaceholderApi::class.java)
    }

    val postsRepository: PostsRepository by lazy {
        PostsRepositoryImpl(jsonPlaceholderApi)
    }
}