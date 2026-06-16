package com.example.doraapps.Home.pertemuan6

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface NewsService {
    @GET("api/cnn-news/nasional")
    fun getNews(): Call<NewsResponse>

    companion object {
        private const val BASE_URL = "https://berita-indo-api-next.vercel.app/"

        fun create(): NewsService {
            val retrofit = Retrofit.Builder()
                .addConverterFactory(GsonConverterFactory.create())
                .baseUrl(BASE_URL)
                .build()
            return retrofit.create(NewsService::class.java)
        }
    }
}