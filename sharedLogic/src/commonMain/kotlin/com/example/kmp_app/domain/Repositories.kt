package com.example.news_kmp.domain.repositories

import Article
import kotlinx.coroutines.flow.Flow

interface ArticleRepository {

    fun getNews(): Flow<List<Article>>

    suspend fun addToFavorites(article: Article)



}