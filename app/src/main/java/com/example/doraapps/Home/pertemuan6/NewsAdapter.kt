package com.example.doraapps.Home.pertemuan6

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.doraapps.R

class NewsAdapter(private var newsList: List<NewsItem>) :
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    class NewsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivNews: ImageView = view.findViewById(R.id.ivNews)
        val tvTitle: TextView = view.findViewById(R.id.tvNewsTitle)
        val tvDate: TextView = view.findViewById(R.id.tvNewsDate)
        val tvDesc: TextView = view.findViewById(R.id.tvNewsDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news, parent, false)
        return NewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val news = newsList[position]
        holder.tvTitle.text = news.title
        // Mengambil 10 karakter pertama untuk tanggal (YYYY-MM-DD)
        holder.tvDate.text = if (news.isoDate.length >= 10) news.isoDate.substring(0, 10) else news.isoDate
        holder.tvDesc.text = news.contentSnippet

        Glide.with(holder.itemView.context)
            .load(news.image.small)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .into(holder.ivNews)
    }

    override fun getItemCount(): Int = newsList.size

    fun updateData(newList: List<NewsItem>) {
        this.newsList = newList
        notifyDataSetChanged()
    }
}