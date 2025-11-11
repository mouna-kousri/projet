package com.example.anonypost.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.anonypost.manager.AuthManager

@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(Unit) {
        AuthManager.signInAnonymously(
            onSuccess = {
                navController.navigate("feed") {
                    popUpTo(0) { inclusive = true }
                }
            },
            onFailure = { /* retry logic */ }
        )
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
            Text("Connexion anonyme en cours...")
        }
    }
}