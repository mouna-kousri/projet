package com.example.anonypost.manager

import com.google.firebase.auth.FirebaseAuth

object AuthManager {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signInAnonymously(
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        auth.signInAnonymously()
            .addOnSuccessListener {
                val userId = it.user?.uid
                println("Connecté anonymement : $userId") // Ici, c’est ton println
                onSuccess() // Appelle le succès
            }
            .addOnFailureListener { exception ->
                onFailure(exception)
            }
    }

    fun getCurrentUserId(): String? = auth.currentUser?.uid
}