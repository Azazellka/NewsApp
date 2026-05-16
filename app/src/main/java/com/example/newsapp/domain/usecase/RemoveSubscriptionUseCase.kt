package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.repository.NewsRepository

class RemoveSubscriptionUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(topic: String) {
        repository.removeSubscription(topic)
    }
}