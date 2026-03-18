package com.example.projetohttprequest.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.projetohttprequest.ui.components.PostCard
import com.example.projetohttprequest.viewmodel.PostViewModel

@Composable
fun PostScreen(navController: NavHostController, viewModel: PostViewModel = viewModel()) {
    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(10.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("POSTS - Para ler ele pode clicar nele")
            Spacer(modifier = Modifier.padding(16.dp))
            LazyColumn() {
                items(viewModel.posts){ post ->
                    Box(
                        modifier = Modifier.clickable{
                            navController.navigate("post/${post.id}")
                        }
                    ){
                        PostCard(post)
                    }
                }
            }
        }
    }
}