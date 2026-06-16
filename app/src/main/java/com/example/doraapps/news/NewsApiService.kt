package com.example.doraapps.news

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("v2/top-headlines")
    fun getBinaDesaNews(
        @Query("q") query: String = "desa",
        @Query("apiKey") apiKey: String = "8bba77e64177431fa76ffae7df2a00c1"
    ): Call<NewsResponse>

    companion object {
        val instance: NewsApiService by lazy {
            Retrofit.Builder()
                .baseUrl("https://newsapi.org/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(NewsApiService::class.java)
        }
    }
}