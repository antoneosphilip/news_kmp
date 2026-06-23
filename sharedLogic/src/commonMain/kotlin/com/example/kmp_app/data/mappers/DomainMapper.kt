package com.example.kmpnewsdemo.data.mappers

import Article
import com.example.kmpnewsdemo.data.network.model.NetworkArticle

fun NetworkArticle.toUIArticle(): Article {

    return Article(
        title = this.title,
        description = this.description ?: "",
        imageURL = this.imageURL ?: "",
        publishDate = this.date
    )

}