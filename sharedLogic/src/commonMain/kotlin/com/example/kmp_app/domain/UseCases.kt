package com.example.kmpnewsdemo.domain

import Article
import com.example.news_kmp.domain.repositories.ArticleRepository

class GetArticlesUseCase(private val articleRepository: ArticleRepository)  {

    operator fun invoke() = articleRepository.getNews()

}

class AddToFavoritesUseCase(private val articleRepository: ArticleRepository) {

    suspend operator fun invoke(article: Article) = articleRepository.addToFavorites(article)

}

