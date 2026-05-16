package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.repository.NewsRepository

class UpdateArticlesForAllSubscriptionUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke() {
        repository.updateArticlesForAllSubscription()
    }
}