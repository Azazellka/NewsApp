package com.example.newsapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("v2/everything?q=bitcoin&apiKey=333dfb340a4c49f0aa1b0cba29684d36")
    suspend fun loadArticles(
        @Query("q") topic: String
    ): NewsResponseDto
}