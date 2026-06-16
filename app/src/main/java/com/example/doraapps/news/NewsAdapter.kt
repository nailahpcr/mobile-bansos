package com.example.doraapps.news

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.doraapps.R

class NewsAdapter(private var articles: List<NewsArticle>) :
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_news, parent, false)
        return NewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(articles[position])
    }

    override fun getItemCount(): Int = articles.size

    fun updateData(newArticles: List<NewsArticle>) {
        this.articles = newArticles
        notifyDataSetChanged()
    }

    class NewsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val ivNews: ImageView = view.findViewById(R.id.ivNews)
        private val tvNewsTitle: TextView = view.findViewById(R.id.tvNewsTitle)
        private val tvNewsDesc: TextView = view.findViewById(R.id.tvNewsDesc)

        fun bind(article: NewsArticle) {
            tvNewsTitle.text = article.title
            tvNewsDesc.text = article.description ?: "Tidak ada deskripsi singkat untuk berita ini."

            Glide.with(itemView.context)
                .load(article.urlToImage)
                .placeholder(R.drawable.ic_launcher_foreground) // Ambil resource bawaan agar aman
                .error(R.drawable.ic_launcher_foreground)
                .into(ivNews)
        }
    }
}