package com.example.doraapps.List

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.doraapps.database.AppDatabase
import com.example.doraapps.database.BansosEntity
import com.example.doraapps.databinding.FragmentListBinding

class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase
    private lateinit var bansosAdapter: BansosAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getDatabase(requireContext())
        
        // Cek dan isi data awal jika database kosong
        seedDatabaseIfNeeded()

        setupRecyclerView()
        loadBansosData()

        // Handle Klik Tambah Bansos
        binding.btnAddBansos.setOnClickListener {
            val title = binding.etBansosTitle.text.toString().trim()
            val desc = binding.etBansosDesc.text.toString().trim()

            if (title.isNotEmpty() && desc.isNotEmpty()) {
                val newBansos = BansosEntity(
                    imageUrl = "https://images.unsplash.com/photo-1593113598332-cd59a93c6134?w=400", // Default Image
                    title = title,
                    description = desc
                )
                
                db.bansosDao().insertAll(listOf(newBansos))
                
                binding.etBansosTitle.text?.clear()
                binding.etBansosDesc.text?.clear()
                
                Toast.makeText(requireContext(), "Program Berhasil Ditambah", Toast.LENGTH_SHORT).show()
                loadBansosData()
            } else {
                Toast.makeText(requireContext(), "Lengkapi Judul dan Deskripsi", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupRecyclerView() {
        bansosAdapter = BansosAdapter(emptyList()) { bansos ->
            showDeleteDialog(bansos)
        }
        
        binding.rvBansos.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = bansosAdapter
        }
    }

    private fun showDeleteDialog(bansos: BansosEntity) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Program")
            .setMessage("Apakah Anda yakin ingin menghapus program ${bansos.title}?")
            .setPositiveButton("Hapus") { _, _ ->
                db.bansosDao().deleteBansos(bansos)
                loadBansosData()
                Toast.makeText(requireContext(), "${bansos.title} dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun loadBansosData() {
        val data = db.bansosDao().getAllBansos()
        bansosAdapter.updateData(data)
    }

    private fun seedDatabaseIfNeeded() {
        val currentData = db.bansosDao().getAllBansos()
        if (currentData.isEmpty()) {
            val initialList = listOf(
                BansosEntity(
                    imageUrl = "https://images.unsplash.com/photo-1593113598332-cd59a93c6134?w=400",
                    title = "Bansos Tunai (BST)",
                    description = "Bantuan uang tunai untuk keluarga terdampak."
                ),
                BansosEntity(
                    imageUrl = "https://images.unsplash.com/photo-1582213782179-e0d53f98f2ca?w=400",
                    title = "Bantuan Sembako",
                    description = "Distribusi kebutuhan pangan pokok bulanan."
                ),
                BansosEntity(
                    imageUrl = "https://images.unsplash.com/photo-1584515933487-779824d29309?w=400",
                    title = "Bantuan Kesehatan",
                    description = "Subsidi obat-obatan dan layanan kesehatan desa."
                )
            )
            db.bansosDao().insertAll(initialList)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}