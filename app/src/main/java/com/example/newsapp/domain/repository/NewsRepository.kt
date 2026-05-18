package com.example.newsapp.domain.repository

import com.example.newsapp.domain.entity.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getAllSubscription(): Flow<List<String>>

    suspend fun addSubscription(topic: String)

    suspend fun removeSubscription(topic: String)

    suspend fun updateArticlesByTopic(topic: String)

    suspend fun updateArticlesForAllSubscription()

    fun getArticlesByTopics(topics: List<String>): Flow<List<Article>>

    suspend fun clearAllArticles(topics: List<String>)

}