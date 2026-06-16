package com.example.doraapps.Home.pertemuan6

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.doraapps.Home.pertemuan7.SevenActivity
import com.example.doraapps.R
import com.example.doraapps.databinding.FragmentHomeBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var newsAdapter: NewsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUI()
        setupRecyclerView()
        fetchNews()
    }

    private fun setupUI() {
        // Set teks deskripsi project
        binding.tvTitle.text = "Project Desa Bansos"
        binding.tvDesc.text =
            "Aplikasi Desa Bansos membantu masyarakat dalam mengakses informasi bantuan sosial secara cepat, transparan, dan tepat sasaran. " +
                    "Melalui sistem ini, data penerima bantuan dapat dikelola dengan lebih efisien serta mendukung program Bina Desa."

        // Tombol ke halaman Web (Bina Desa)
        binding.btnBinaDesa.setOnClickListener {
            (activity as? MainActivityP6)?.let { mainActivity ->
                mainActivity.binding.bottomNavigation.selectedItemId = R.id.nav_web
            }
        }

        // Tombol ke halaman Pertemuan 7 (TabLayout & RecyclerView)
        binding.btnPertemuan7.setOnClickListener {
            val intent = Intent(requireContext(), SevenActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupRecyclerView() {
        // Inisialisasi adapter dengan list kosong (menggunakan NewsAdapter lokal)
        newsAdapter = NewsAdapter(mutableListOf())
        binding.rvNewsHome.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = newsAdapter
            isNestedScrollingEnabled = false 
        }
    }

    private fun fetchNews() {
        binding.pbNews.visibility = View.VISIBLE
        
        // Menggunakan NewsService lokal
        val service = NewsService.create()
        service.getNews().enqueue(object : Callback<NewsResponse> {
            override fun onResponse(call: Call<NewsResponse>, response: Response<NewsResponse>) {
                if (_binding == null) return
                
                binding.pbNews.visibility = View.GONE
                if (response.isSuccessful) {
                    val posts = response.body()?.data ?: emptyList()
                    if (posts.isNotEmpty()) {
                        newsAdapter.updateData(posts)
                    } else {
                        Toast.makeText(requireContext(), "Berita kosong", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(requireContext(), "Gagal memuat berita: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                if (_binding == null) return
                
                binding.pbNews.visibility = View.GONE
                Toast.makeText(requireContext(), "Error Jaringan: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}