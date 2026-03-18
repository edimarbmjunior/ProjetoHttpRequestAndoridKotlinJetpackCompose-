package com.example.projetohttprequest.data.repositories

import com.example.projetohttprequest.data.models.Post
import com.example.projetohttprequest.data.remotes.RetrofitInstance

class PostRepository {
    suspend fun fetchPosts():List<Post> {
        return RetrofitInstance.api.getPosts();
    }

    suspend fun fetchPostById(id:Int): Post{
        return RetrofitInstance.api.getPostById(id);
    }

}