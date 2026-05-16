package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.repository.NewsRepository

class AddSubscriptionUseCase(
    private val repository: NewsRepository
){
    suspend operator fun invoke(topic: String) {
        repository.addSubscription(topic)
        repository.updateArticlesByTopic(topic)
    }
}