package com.example.kmpnewsdemo.di

import com.example.kmpnewsdemo.persentation.ArticleViewModel
import org.koin.dsl.module

val presentationModule = module {
    factory { ArticleViewModel(get(), get()) }
}
