package com.example.projetohttprequest.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetohttprequest.data.models.Post
import com.example.projetohttprequest.data.repositories.PostRepository
import kotlinx.coroutines.launch

class PostViewModel: ViewModel() {
    var posts  = mutableStateListOf<Post>()
    var post = mutableStateOf<Post?>(null)

    fun loadPosts(){
        viewModelScope.launch {
            try {
                posts.clear()
                posts.addAll(PostRepository().fetchPosts())
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }

    fun loadPostById(id: Int){
        viewModelScope.launch {
            try {
                post.value = PostRepository().fetchPostById(id)
            }catch (e: Exception){
                post.value = null
                e.printStackTrace()
            }
        }
    }
}