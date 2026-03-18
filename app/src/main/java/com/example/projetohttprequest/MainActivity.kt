package com.example.projetohttprequest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projetohttprequest.ui.screen.PostScreen
import com.example.projetohttprequest.ui.screen.SingePostScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "posts"
    ) {
        composable ("posts"){
            PostScreen(navController)
        }
        composable("post/{idPost}") { arguments ->
            val idPost = arguments.arguments?.getString("idPost")?.toIntOrNull() ?: 0
            SingePostScreen(id = idPost, navController)
        }
    }
}