package com.example.anonypost.data

// data/Post.kt
data class Post(
    val id: String = "",
    val content: String = "",
    val authorId: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val likes: Int = 0,
    val likeUserIds: List<String> = emptyList(),
    val comments: List<Comment> = emptyList()
)

data class Comment(
    val id: String = "",
    val content: String = "",
    val authorId: String = "",
    val timestamp: Long = System.currentTimeMillis()
)