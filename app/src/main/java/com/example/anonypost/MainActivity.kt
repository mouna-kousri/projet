package com.example.anonypost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.anonypost.ui.screens.FeedScreen
import com.example.anonypost.ui.screens.PostScreen
import com.example.anonypost.ui.screens.SplashScreen
import com.example.anonypost.ui.theme.AnonyPostTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AnonyPostTheme {
                AppNavHost()
            }
        }
    }
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("feed") { FeedScreen(navController) }
        composable("post") { PostScreen(navController) }
    }
}