package com.example.anonypost.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Comment
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.anonypost.data.Post
import com.example.anonypost.manager.AuthManager
import com.example.anonypost.repository.PostRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostCard(post: Post, repository: PostRepository) {
    var liked by remember { mutableStateOf(AuthManager.getCurrentUserId() in post.likeUserIds) }
    var showCommentDialog by remember { mutableStateOf(false) }
    var commentText by remember { mutableStateOf("") }

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = post.content,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {
                    if (!liked) {
                        repository.likePost(post.id,
                            onSuccess = { liked = true },
                            onFailure = { }
                        )
                    }
                }) {
                    Icon(
                        imageVector = if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Like",
                        tint = if (liked) Color.Red else LocalContentColor.current
                    )
                }
                Text("${post.likes}", style = MaterialTheme.typography.bodyMedium)

                Spacer(modifier = Modifier.width(16.dp))

                IconButton(onClick = { showCommentDialog = true }) {
                    Icon(Icons.Default.Comment, contentDescription = "Comment")
                }
            }

            // Commentaires
            post.comments.forEach { comment ->
                Text(
                    text = "→ ${comment.content}",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }
        }
    }

    if (showCommentDialog) {
        AlertDialog(
            onDismissRequest = { showCommentDialog = false },
            title = { Text("Ajouter un commentaire") },
            text = {
                TextField(
                    value = commentText,
                    onValueChange = { commentText = it },
                    placeholder = { Text("Ton commentaire...") }
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    if (commentText.isNotBlank()) {
                        repository.addComment(post.id, commentText,
                            onSuccess = {
                                showCommentDialog = false
                                commentText = ""
                            },
                            onFailure = { }
                        )
                    }
                }) {
                    Text("Envoyer")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCommentDialog = false }) {
                    Text("Annuler")
                }
            }
        )
    }
}