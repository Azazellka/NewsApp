package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.repository.NewsRepository

class ClearAllArticlesUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(topics: List<String>) {
        repository.clearAllArticles(topics)
    }
}