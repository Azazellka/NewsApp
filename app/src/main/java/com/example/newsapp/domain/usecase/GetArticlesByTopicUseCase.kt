package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.entity.Article
import com.example.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class GetArticlesByTopicUseCase(
    private val  repository: NewsRepository
) {
    operator fun invoke(topic: String): Flow<List<Article>> {
        return repository.getArticlesByTopic(topic)
    }
}