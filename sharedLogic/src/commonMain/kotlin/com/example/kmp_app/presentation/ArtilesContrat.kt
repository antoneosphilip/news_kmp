package com.example.kmpnewsdemo.persentation

import Article


data class ArticlesState(
    val isLoading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val errorMessage: String? = null
)

sealed interface ArticlesIntent{

    object LoadArticles: ArticlesIntent

    data class AddToFavorites(val article: Article): ArticlesIntent

}