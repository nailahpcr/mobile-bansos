package com.example.doraapps.Home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.doraapps.R
import com.example.doraapps.news.NewsAdapter
import com.example.doraapps.news.NewsApiService
import com.example.doraapps.news.NewsResponse
import com.example.doraapps.news.NewsArticle
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment() {

    private lateinit var newsAdapter: NewsAdapter
    private lateinit var rvNewsHome: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        rvNewsHome = view.findViewById(R.id.rvNewsHome)
        rvNewsHome.layoutManager = LinearLayoutManager(requireContext())

        newsAdapter = NewsAdapter(emptyList<NewsArticle>())
        rvNewsHome.adapter = newsAdapter

        fetchApiNews()

        return view
    }

    private fun fetchApiNews() {
        NewsApiService.instance.getBinaDesaNews().enqueue(object : Callback<NewsResponse> {
            override fun onResponse(call: Call<NewsResponse>, response: Response<NewsResponse>) {
                if (response.isSuccessful && isAdded) {
                    val articles = response.body()?.articles ?: emptyList()
                    newsAdapter.updateData(articles)
                } else if (isAdded) {
                    Toast.makeText(requireContext(), "Gagal memuat respon data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                if (isAdded) {
                    Toast.makeText(requireContext(), "Masalah Jaringan: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            }
        })
    }
}