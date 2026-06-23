package com.example.kmpnewsdemo.data.repository

import Article
import com.example.kmpnewsdemo.data.local.ArticleDao
import com.example.kmpnewsdemo.data.local.LocalArticle
import com.example.kmpnewsdemo.data.mappers.toUIArticle
import com.example.kmpnewsdemo.data.network.ArticleService

import com.example.news_kmp.domain.repositories.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Repository(
    private  val articleService: ArticleService,
    private  val articleDao: ArticleDao
): ArticleRepository {

    override fun getNews(): Flow<List<Article>> {
       return flow {
           val networkArticles = articleService.fetchArticles()

           val mappedArticles = networkArticles.map { it.toUIArticle() }

           emit(mappedArticles)
       }
    }

    override suspend fun addToFavorites(article: Article) {
        val localArticle = LocalArticle(
            title = article.title,
            description = article.description,
            date = article.publishDate,
            imageURL = article.imageURL
        )
        articleDao.insertArticle(localArticle)
    }


}