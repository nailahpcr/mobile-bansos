package com.example.doraapps.Home.pertemuan6

data class NewsResponse(
    val success: Boolean,
    val message: String,
    val data: List<NewsItem>
)

data class NewsItem(
    val title: String,
    val link: String,
    val contentSnippet: String,
    val isoDate: String,
    val image: NewsImage
)

data class NewsImage(
    val small: String,
    val large: String
)