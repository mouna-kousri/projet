package com.example.anonypost.repository

import com.example.anonypost.data.Comment
import com.example.anonypost.data.Post
import com.example.anonypost.manager.AuthManager
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import java.util.UUID

class PostRepository {
    private val db = FirebaseFirestore.getInstance()
    private val postsRef = db.collection("posts")

    fun addPost(
        content: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val userId = AuthManager.getCurrentUserId() ?: return onFailure(Exception("Not logged in"))

        val post = Post(
            id = postsRef.document().id,
            content = content,
            authorId = userId
        )

        postsRef.document(post.id)
            .set(post)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }

    fun getPosts(
        onSuccess: (List<Post>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        postsRef.orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onFailure(error)
                    return@addSnapshotListener
                }
                val posts = snapshot?.toObjects(Post::class.java) ?: emptyList()
                onSuccess(posts)
            }
    }

    fun likePost(
        postId: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val userId = AuthManager.getCurrentUserId() ?: return onFailure(Exception("Not logged in"))
        val postRef = postsRef.document(postId)

        db.runTransaction { transaction ->
            val snapshot = transaction.get(postRef)
            val currentLikes = snapshot.getLong("likes")?.toInt() ?: 0
            val likeUserIds = snapshot.get("likeUserIds") as? List<String> ?: emptyList()

            if (userId !in likeUserIds) {
                transaction.update(postRef, "likes", currentLikes + 1)
                transaction.update(postRef, "likeUserIds", likeUserIds + userId)
            }
        }
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }

    fun addComment(
        postId: String,
        content: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val userId = AuthManager.getCurrentUserId() ?: return onFailure(Exception("Not logged in"))
        val comment = Comment(
            id = UUID.randomUUID().toString(),
            content = content,
            authorId = userId
        )

        postsRef.document(postId)
            .update("comments", FieldValue.arrayUnion(comment))
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }
}