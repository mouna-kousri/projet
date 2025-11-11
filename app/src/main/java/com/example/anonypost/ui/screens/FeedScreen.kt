package com.example.anonypost.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.anonypost.data.Post
import com.example.anonypost.repository.PostRepository
import com.example.anonypost.ui.components.PostCard

@Composable
fun FeedScreen(navController: NavController) {
    val posts = remember { mutableStateListOf<Post>() }
    val repository = remember { PostRepository() }

    LaunchedEffect(Unit) {
        repository.getPosts(
            onSuccess = { newPosts ->
                posts.clear()
                posts.addAll(newPosts)
            },
            onFailure = { }
        )
    }

    Scaffold(
        topBar = {
            SmallTopAppBar(title = { Text("AnonyPost") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("post") }) {
                Icon(Icons.Default.Add, contentDescription = "Nouveau post")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(posts.size) { index ->
                PostCard(post = posts[index], repository = repository)
            }
        }
    }
}