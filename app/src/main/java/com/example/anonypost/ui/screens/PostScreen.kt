package com.example.anonypost.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.anonypost.repository.PostRepository

@Composable
fun PostScreen(navController: NavController) {
    var content by remember { mutableStateOf("") }
    val repository = remember { PostRepository() }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Quoi de neuf ?") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            maxLines = 5
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (content.isNotBlank()) {
                    repository.addPost(content,
                        onSuccess = {
                            navController.popBackStack()
                        },
                        onFailure = { }
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Publier anonymement")
        }
    }
}