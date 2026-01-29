package com.example.myapplication.features.jsonplaceholder.domain.entities

data class Post(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)
