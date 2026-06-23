package com.example.kmpnewsdemo.di

import com.example.kmpnewsdemo.data.repository.Repository
import com.example.kmpnewsdemo.domain.AddToFavoritesUseCase
import com.example.kmpnewsdemo.domain.GetArticlesUseCase
import com.example.news_kmp.domain.repositories.ArticleRepository
import org.koin.dsl.module

val domainModule = module {

    single<ArticleRepository> { Repository(get(), get())}

    factory { GetArticlesUseCase(get()) }
    factory { AddToFavoritesUseCase(get()) }
}