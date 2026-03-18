package com.example.projetohttprequest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.projetohttprequest.ui.screen.PostScreen
import com.example.projetohttprequest.ui.theme.ProjetoHttpRequestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostScreen()
        }
    }
}

@Composable
fun Nagationpost(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable ("login"){
            LoginScreen(navController)
        }
        composable("gallery/{username}") { arguments ->
            val name = arguments.arguments?.getString("username") ?: "Usuário";
            GalleryScreen(name)
        }
    }
}