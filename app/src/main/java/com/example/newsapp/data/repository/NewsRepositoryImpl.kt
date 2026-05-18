package com.example.newsapp.data.repository

import android.util.Log
import com.example.newsapp.data.local.ArticleDbModel
import com.example.newsapp.data.local.NewsDao
import com.example.newsapp.data.local.SubscriptionDbModel
import com.example.newsapp.data.mapper.toDbModel
import com.example.newsapp.data.mapper.toEntities
import com.example.newsapp.data.remote.NewsApiService
import com.example.newsapp.domain.entity.Article
import com.example.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val newsDao: NewsDao,
    private val newsApiService: NewsApiService
) : NewsRepository {
    override fun getAllSubscription(): Flow<List<String>> {
        return newsDao.getAllSubscription().map { subscription ->
            subscription.map {
                it.topic
            }
        }
    }

    override suspend fun addSubscription(topic: String) {
        newsDao.addSubscription(SubscriptionDbModel(topic))
    }

    override suspend fun removeSubscription(topic: String) {
        newsDao.deleteSubscription(SubscriptionDbModel(topic))
    }

    override suspend fun updateArticlesByTopic(topic: String) {
        val articles = loadArticles(topic)
        newsDao.addArticles(articles)
    }

    private suspend fun loadArticles(topic: String): List<ArticleDbModel> {
        return try {
            newsApiService.loadArticles(topic).toDbModel(topic)
        } catch (e: Exception) {
            if (e is CancellationException) {
                throw e
            }
            Log.e("NewsRepository", e.stackTraceToString())
            listOf()
        }
    }

    override suspend fun updateArticlesForAllSubscription() {
        val subscription = newsDao.getAllSubscription().first()
        coroutineScope {
            subscription.forEach {
                launch {
                    updateArticlesByTopic(it.topic)
                }
            }
        }
    }

    override fun getArticlesByTopics(topics: List<String>): Flow<List<Article>> {
        return newsDao.getAllArticlesByTopics(topics).map {
            it.toEntities()
        }
    }

    override suspend fun clearAllArticles(topics: List<String>) {
        newsDao.deleteArticlesByTopics(topics)
    }
}