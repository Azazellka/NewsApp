package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class GetAllSubscriptionUseCase(
    private val repository: NewsRepository
) {
    operator fun invoke(): Flow<List<String>> {
        return repository.getAllSubscription()
    }
}